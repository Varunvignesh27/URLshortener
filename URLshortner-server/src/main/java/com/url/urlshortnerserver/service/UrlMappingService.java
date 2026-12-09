package com.url.urlshortnerserver.service;

public interface UrlMappingService {
    public String getShortUrl(String originalUrl);
    public String getOriginalUrl(String ShortUrl);
}
