package com.url.urlshortnerserver.service;

import com.url.urlshortnerserver.entity.UrlMapping;

public interface UrlMappingService {
    public UrlMapping getShortUrl(String originalUrl);
    public String getOriginalUrl(String ShortUrl);
    public void updateClicks(String Shorturl);
}
