package org.example.exception;

import org.springframework.http.HttpStatus;

public class ApiClientException extends RuntimeException {

    private final HttpStatus status;

    public ApiClientException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
