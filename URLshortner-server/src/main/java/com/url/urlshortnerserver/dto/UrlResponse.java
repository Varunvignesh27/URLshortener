package com.url.urlshortnerserver.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class UrlResponse {
    public String shortUrl;
    public String originalUrl;
    public LocalDateTime expireAt;
}
