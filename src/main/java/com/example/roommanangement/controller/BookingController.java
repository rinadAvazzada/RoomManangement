package com.example.roommanangement.controller;


import com.example.roommanangement.entity.BookingEntity;
import com.example.roommanangement.enums.BookingStatus;
import com.example.roommanangement.repository.BookingRepository;
import com.example.roommanangement.service.BookingService;
import jakarta.persistence.metamodel.StaticMetamodel;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService bookingService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    void createBooking(@RequestBody BookingEntity bookingEntity) {
         bookingService.createBooking(bookingEntity);
    }

    @GetMapping("/{id}")
    void findById(@PathVariable long id) {
        bookingService.getBookingById(id);
    }

    @GetMapping
    List<BookingEntity> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @PatchMapping("/{id}/cancel")
    void cancelBooking(@PathVariable long id) {
        bookingService.cancelBooking(id);
    }

    @GetMapping
    public List<BookingEntity> getBookings(
            @RequestParam(required = false) String customerEmail,
            @RequestParam(required = false) String customerFirstName,
            @RequestParam(required = false) String customerLastName,
            @RequestParam(required = false) Long roomId,
            @RequestParam(required = false) BookingStatus status,
            @RequestParam(required = false) LocalDate checkInDate,
            @RequestParam(required = false) LocalDate checkOutDate
    ) {
        return bookingService.filterBookings(
                customerEmail,
                customerFirstName,
                customerLastName,
                roomId,
                status,
                checkInDate,
                checkOutDate
        );
    }


}
