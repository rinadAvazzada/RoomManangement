package com.example.roommanangement.controller;

import com.example.roommanangement.Exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.lang.IllegalStateException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BookingNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse handleNotFoundException(BookingNotFoundException ex) {
        return new GeneralExceptionResponse(ex.getMessage(),"BOOKING_NOT_FOUND");
    }

    @ExceptionHandler(BookingAlreadyExists.class)
    public GeneralExceptionResponse handleBookingAlreadyExists(BookingAlreadyExists ex) {
        return new GeneralExceptionResponse(ex.getMessage(),"BOOKING_ALREADY_EXISTS");
    }

    @ExceptionHandler(IllegalStateException.class)
    public GeneralExceptionResponse handleIllegalStateException(IllegalStateException ex) {
        return new GeneralExceptionResponse(ex.getMessage(),"ILLEGAL_STATE");
    }

    @ExceptionHandler(InvalidBookingInformation.class)
    public GeneralExceptionResponse handleInvalidBookingInformation(InvalidBookingInformation ex) {
        return new GeneralExceptionResponse(ex.getMessage(),"INVALID_BOOKING_INFORMATION");
    }

    @ExceptionHandler(RoomNotFoundException.class)
    public GeneralExceptionResponse handleRoomNotFound(RoomNotFoundException ex) {
        return new GeneralExceptionResponse(ex.getMessage(),"ROOM_NOT_FOUND");
    }




}
