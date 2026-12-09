package com.url.urlshortnerserver.scheduler;

import com.url.urlshortnerserver.repository.UrlMappingRepository;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.logging.Logger;

@Slf4j
@Component
public class UrlCleanupScheduler {

    private final UrlMappingRepository urlMappingRepository;

    public UrlCleanupScheduler(UrlMappingRepository urlMappingRepository) {
        this.urlMappingRepository = urlMappingRepository;
    }

    @Scheduled(cron = "${url.scheduler-cron}")
    @CacheEvict(cacheNames = "urls",allEntries = true)
    public void deleteExpiredURL(){
        int deleted = urlMappingRepository.deleteExpiredURLs(LocalDateTime.now());
        log.info("Cleanup finished : deleted {} expired URLs",deleted);
}

}
