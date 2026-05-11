package com.example.Jpa_Coffee.Api;

public class ApiException extends  RuntimeException {
    public  ApiException(String message){
        super(message);
    }
}
