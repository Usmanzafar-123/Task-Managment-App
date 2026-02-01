package com.example.demo.model;

public record GreetingRequest(
    String userName,
    String emailID
) {
}