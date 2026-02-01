package com.example.demo.model;

public record GreetingResponse(
    String message, 
    String appName, 
    String status, 
    long timestamp
) {
}