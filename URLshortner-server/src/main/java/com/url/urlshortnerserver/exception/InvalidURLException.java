package com.url.urlshortnerserver.exception;

public class InvalidURLException extends RuntimeException{
    public InvalidURLException(String msg){
        super(msg);
    }
}
