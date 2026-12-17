package com.example.roommanangement.Exceptions;

public class InvalidBookingInformation extends RuntimeException {
    public InvalidBookingInformation(String message) {
        super(message);
    }
}
