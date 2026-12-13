package com.url.urlshortnerserver.service.Impl;

import com.url.urlshortnerserver.entity.UrlMapping;
import com.url.urlshortnerserver.exception.InvalidURLException;
import com.url.urlshortnerserver.exception.UrlNotFoundException;
import com.url.urlshortnerserver.repository.UrlMappingRepository;
import com.url.urlshortnerserver.service.UrlLookup;
import com.url.urlshortnerserver.service.UrlMappingService;
import com.url.urlshortnerserver.shortner.RandomShortener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
public class UrlMappingServiceImpl implements UrlMappingService {

    @Autowired
    private final UrlMappingRepository urlMappingRepository;
    private final RandomShortener randomShortener;
    private final UrlLookup urlLookup;

    @Value("${url.expire-days}")
    private int expireDays;

    public UrlMappingServiceImpl(UrlMappingRepository urlMappingRepository, RandomShortener randomShortener, UrlLookup urlLookup) {
        this.urlMappingRepository = urlMappingRepository;
        this.randomShortener = randomShortener;
        this.urlLookup = urlLookup;
    }

    public UrlMapping getShortUrl(String originalUrl){

        if(originalUrl == null)
            throw new InvalidURLException("Invalid URL ! : " + originalUrl);

        UrlMapping urlMapping = new UrlMapping();

        urlMapping.setOriginalUrl(normalizeUrl(originalUrl));
        urlMapping.setShortUrl(generateShortUrl());
        urlMapping.setCreatedAt(LocalDateTime.now());
        urlMapping.setExpiredAt(LocalDateTime.now().plusDays(expireDays));

        urlMapping = urlMappingRepository.save(urlMapping);
        return urlMapping;
    }

    private String normalizeUrl(String url){
        url = url.trim();

        if(!url.startsWith("http://") && !url.startsWith("https://")){
            url = "https://" + url;
        }
        return url;
    }

    public String generateShortUrl(){
        String url = "";
        int cnt = 0;

        do{
            url = randomShortener.encode();
            cnt++;
            if(cnt > 10){
                throw new IllegalStateException("Couldn't generate unique code ,code limit reached!!");
            }
        }while(urlMappingRepository.existsByShortUrl(url));

        return url;
    }

    public String getOriginalUrl(String ShortUrl){
        return urlLookup.findOriginalurl(ShortUrl);
    }
}
