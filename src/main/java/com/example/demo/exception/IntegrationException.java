package com.example.demo.exception;


import org.springframework.http.HttpStatus;

public class IntegrationException extends RuntimeException {

    private final int statusCode;
    private final String responseBody;

    public IntegrationException(String message, int statusCode, String responseBody) {
        super(message);
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }

    public IntegrationException(String message, Throwable cause, int statusCode, String responseBody) {
        super(message, cause);
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getResponseBody() {
        return responseBody;
    }

    public HttpStatus getHttpStatus() {
        return HttpStatus.resolve(statusCode);
    }
}