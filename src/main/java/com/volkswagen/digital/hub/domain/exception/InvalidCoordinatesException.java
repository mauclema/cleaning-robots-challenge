package com.volkswagen.digital.hub.domain.exception;

public class InvalidCoordinatesException extends RuntimeException{
    public InvalidCoordinatesException(String message) {
        super(message);
    }
}
