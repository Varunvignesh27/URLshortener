package com.url.urlshortnerserver.controller;

import com.url.urlshortnerserver.dto.UrlRequest;
import com.url.urlshortnerserver.dto.UrlResponse;
import com.url.urlshortnerserver.entity.UrlMapping;
import com.url.urlshortnerserver.service.UrlMappingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api")
public class UrlMappingController {

    @Autowired
    private final UrlMappingService urlMappingService;
    @Value("${app.base-url}")
    private String baseUrl;

    public UrlMappingController(UrlMappingService urlMappingService) {
        this.urlMappingService = urlMappingService;
    }

    @PostMapping("/shorten")
    public ResponseEntity<UrlResponse> shorten(@RequestBody UrlRequest request){
        UrlMapping urlMapping = urlMappingService.getShortUrl(request.url);
        String shorturl = baseUrl + urlMapping.getShortUrl();
        UrlResponse response = new UrlResponse(shorturl,urlMapping.getOriginalUrl(),urlMapping.getExpiredAt());

        return ResponseEntity.status(HttpStatus.OK)
                .body(response);
    }

    @GetMapping("{shorturl}")
    public ResponseEntity<Void> redirect(@PathVariable String shorturl){
        String originalurl = urlMappingService.getOriginalUrl(shorturl);
        urlMappingService.updateClicks(shorturl);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(originalurl))
                .build();
    }

    @GetMapping("/check/{shortUrl}")
    public ResponseEntity<Void> checkUrl(@PathVariable String shortUrl){
        urlMappingService.getOriginalUrl(shortUrl);
        return ResponseEntity.status(HttpStatus.OK)
                .build();
    }
}
