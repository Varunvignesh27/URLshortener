package com.url.urlshortnerserver.service;

import com.url.urlshortnerserver.entity.UrlMapping;
import com.url.urlshortnerserver.exception.UrlNotFoundException;
import com.url.urlshortnerserver.repository.UrlMappingRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

//which is for cache for getOriginalUrl
@Slf4j
@Component
public class UrlLookup {

    private final UrlMappingRepository urlMappingRepository;

    public UrlLookup(UrlMappingRepository urlMappingRepository) {
        this.urlMappingRepository = urlMappingRepository;
    }

    @Cacheable(cacheNames = "urls",key = "#p0")
    public String findOriginalurl(String Shorturl){

        UrlMapping urlMapping = urlMappingRepository.findByShortUrl(Shorturl)
                .filter(m -> m.getShortUrl().equals(Shorturl))
                .orElseThrow(()->new UrlNotFoundException("404! Url Not Found! :" + Shorturl));

        return urlMapping.getOriginalUrl();
    }
}
