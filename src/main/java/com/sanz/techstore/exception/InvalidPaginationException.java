package com.sanz.techstore.exception;

public class InvalidPaginationException extends RuntimeException{
    public InvalidPaginationException(String message) {
        super(message);
    }
}
