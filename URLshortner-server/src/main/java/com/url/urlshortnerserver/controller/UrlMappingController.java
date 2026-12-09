package com.url.urlshortnerserver.controller;

import com.url.urlshortnerserver.dto.UrlRequest;
import com.url.urlshortnerserver.service.UrlMappingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.web.ReactiveOffsetScrollPositionHandlerMethodArgumentResolver;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Map;

@RestController
public class UrlMappingController {

    @Autowired
    private final UrlMappingService urlMappingService;
    @Value("${app.base-url}")
    private String baseUrl;

    public UrlMappingController(UrlMappingService urlMappingService) {
        this.urlMappingService = urlMappingService;
    }

    @PostMapping("/shorten")
    public ResponseEntity<Map<String,String>> shorten(@RequestBody UrlRequest request){
        String code = urlMappingService.getShortUrl(request.url);
        String shorturl = baseUrl + code;
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("shorturl",shorturl));
    }

    @GetMapping("{shorturl}")
    public ResponseEntity<Void> redirect(@PathVariable String shorturl){
        String originalurl = urlMappingService.getOriginalUrl(shorturl);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(originalurl))
                .build();
    }
}
