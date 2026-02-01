package com.example.demo.exception;

public class ErrorResponse {
    private int status;
    private String message;
    private long timestamp;

    // 1. Default No-Args Constructor (Important for JSON libraries)
    public ErrorResponse() {
        this.timestamp = System.currentTimeMillis();
    }

    // 2. Parameterized Constructor
    public ErrorResponse(int status, String message) {
        this.status = status;
        this.message = message;
        this.timestamp = System.currentTimeMillis();
    }

    // 3. Getters and Setters
    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}