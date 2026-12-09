package com.url.urlshortnerserver.shortner;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class RandomShortener {

    public String secretcode = "ABCDEFGHIJJKLMNOPQRSTUVWXYZ1234567890abcdefghijklmnopqrstuvwxyz";
    private final SecureRandom random = new SecureRandom();

    public String encode(){
        StringBuffer code = new StringBuffer();

        for(int i=0;i<5;i++){
            code.append(secretcode.charAt(random.nextInt(secretcode.length())));
        }

        return code.toString();
    }
}
