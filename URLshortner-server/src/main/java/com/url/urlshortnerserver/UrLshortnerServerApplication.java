package com.url.urlshortnerserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableCaching
public class UrLshortnerServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(UrLshortnerServerApplication.class, args);
    }

}
