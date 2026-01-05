package com.volkswagen.digital.hub.domain.exception;

public class WorkSpaceLimitException extends RuntimeException{
    public WorkSpaceLimitException(String message) {
        super(message);
    }
}
