package com.example.roommanangement.Exceptions;

public class BookingAlreadyExists extends RuntimeException {
    public BookingAlreadyExists(String message) {
        super(message);
    }
}
