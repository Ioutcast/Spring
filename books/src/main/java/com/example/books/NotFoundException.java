package com.example.books;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}