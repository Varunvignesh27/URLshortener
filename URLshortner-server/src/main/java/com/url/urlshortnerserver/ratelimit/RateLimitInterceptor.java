package com.url.urlshortnerserver.ratelimit;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.url.urlshortnerserver.exception.RateLimitExceededException;
import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.ConsumptionProbe;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.Duration;

@Component
public class RateLimitInterceptor implements HandlerInterceptor {

    private final Cache<String, Bucket> createBuckets;
    private final Cache<String, Bucket> redirectBuckets;
    private final Bucket globalCreate;
    private final Bucket globalRedirect;

    private final int createIpCapacity;
    private final int createIpPeriod;
    private final int redirectIpCapacity;
    private final int redirectIpPeriod;

    public RateLimitInterceptor(
            @Value("${ratelimit.create.per-ip.capacity}") int createIpCapacity,
            @Value("${ratelimit.create.per-ip.period-seconds}") int createIpPeriod,
            @Value("${ratelimit.create.global.capacity}") int createGlobalCapacity,
            @Value("${ratelimit.create.global.period-seconds}") int createGlobalPeriod,
            @Value("${ratelimit.redirect.per-ip.capacity}") int redirectIpCapacity,
            @Value("${ratelimit.redirect.per-ip.period-seconds}") int redirectIpPeriod,
            @Value("${ratelimit.redirect.global.capacity}") int redirectGlobalCapacity,
            @Value("${ratelimit.redirect.global.period-seconds}") int redirectGlobalPeriod,
            @Value("${ratelimit.max-tracked-ips}") long maxTrackedIps) {

        this.createIpCapacity = createIpCapacity;
        this.createIpPeriod = createIpPeriod;
        this.redirectIpCapacity = redirectIpCapacity;
        this.redirectIpPeriod = redirectIpPeriod;

        this.createBuckets = newBucketCache(maxTrackedIps);
        this.redirectBuckets = newBucketCache(maxTrackedIps);
        this.globalCreate = newBucket(createGlobalCapacity, createGlobalPeriod);
        this.globalRedirect = newBucket(redirectGlobalCapacity, redirectGlobalPeriod);
    }

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        // CORS preflight must not use up tokens
        if ("OPTIONS".equals(request.getMethod())) {
            return true;
        }

        String ip = clientIp(request);

        System.out.println("RATELIMIT ip=" + ip
                + " xff=" + request.getHeader("X-Forwarded-For")
                + " method=" + request.getMethod() + " uri=" + request.getRequestURI()); // FOR TEST, remove later

        boolean isCreate = "POST".equals(request.getMethod());

        Bucket ipBucket;
        Bucket globalBucket;
        if (isCreate) {
            ipBucket = createBuckets.get(ip, k -> newBucket(createIpCapacity, createIpPeriod));
            globalBucket = globalCreate;
        } else {
            ipBucket = redirectBuckets.get(ip, k -> newBucket(redirectIpCapacity, redirectIpPeriod));
            globalBucket = globalRedirect;
        }

        // per-IP first, so one abusive IP can't drain the global budget
        check(ipBucket);
        check(globalBucket);
        return true;
    }

    // Real client IP behind Railway's proxy.
    // Railway appends the client's address to the END of X-Forwarded-For,
    // so we take the last value. A client can fake earlier values, not the last.
    private String clientIp(HttpServletRequest request) {
        String xff = request.getHeader("X-Forwarded-For");
        if (xff != null && !xff.isBlank()) {
            String[] parts = xff.split(",");
            return parts[parts.length - 1].trim();
        }
        return request.getRemoteAddr();   // local runs have no header
    }

    private void check(Bucket bucket) {
        ConsumptionProbe probe = bucket.tryConsumeAndReturnRemaining(1);
        if (!probe.isConsumed()) {
            long retryAfter = Math.max(1, probe.getNanosToWaitForRefill() / 1_000_000_000);
            throw new RateLimitExceededException(retryAfter);
        }
    }

    private Cache<String, Bucket> newBucketCache(long maxSize) {
        return Caffeine.newBuilder()
                .maximumSize(maxSize)
                .expireAfterAccess(Duration.ofMinutes(10))
                .build();
    }

    private Bucket newBucket(int capacity, int periodSeconds) {
        return Bucket.builder()
                .addLimit(Bandwidth.builder()
                        .capacity(capacity)
                        .refillGreedy(capacity, Duration.ofSeconds(periodSeconds))
                        .build())
                .build();
    }
}