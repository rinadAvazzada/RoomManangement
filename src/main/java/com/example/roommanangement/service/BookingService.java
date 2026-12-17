package com.example.roommanangement.service;

import com.example.roommanangement.Exceptions.BookingAlreadyExists;
import com.example.roommanangement.Exceptions.BookingNotFoundException;
import com.example.roommanangement.Exceptions.InvalidBookingInformation;
import com.example.roommanangement.entity.BookingEntity;
import com.example.roommanangement.enums.BookingStatus;
import com.example.roommanangement.repository.BookingRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final RoomService roomService;

    public BookingEntity getBookingById(Long id) {
        return bookingRepository.findById(id).orElseThrow(() -> new BookingNotFoundException("Booking is not found"));
    }

    public BookingEntity createBooking(BookingEntity bookingEntity) {
        if (bookingEntity.getBookingStatus() == null) {
            bookingEntity.setBookingStatus(BookingStatus.BOOKED);
        }

        if (bookingRepository.existsById(bookingEntity.getBookingId())) {
            throw new BookingAlreadyExists("Booking already exists");
        }

        if(bookingEntity.getCheckInDate().isAfter(bookingEntity.getCheckOutDate()) || bookingEntity.getCheckInDate().isBefore(LocalDate.now())) {
            throw new InvalidBookingInformation("invalid Check in Date");
        }
        roomService.checkRoomAvailability(bookingEntity);
        return bookingRepository.save(bookingEntity);
    }

   public List<BookingEntity> getAllBookings() {
        return bookingRepository.findAll();
   }

   public void cancelBooking(Long id){
        BookingEntity booking = bookingRepository.findById(id).orElseThrow(() -> new BookingNotFoundException("Booking is not found"));

        if(booking.getBookingStatus().equals(BookingStatus.CANCELLED) || booking.getBookingStatus().equals(BookingStatus.CHECKED_OUT ))
       {
           throw new IllegalStateException("Booking is already cancelled");
       }
        booking.setBookingStatus(BookingStatus.CANCELLED);
   }

   @Transactional
   public void checkIn(Long bookingId){
        BookingEntity bookingEntity = getBookingById(bookingId);
        if(!bookingEntity.getBookingStatus().equals(BookingStatus.BOOKED)){
            throw new InvalidBookingInformation("Booking Status is: "  + bookingEntity.getBookingStatus());
        }

        bookingEntity.setBookingStatus(BookingStatus.CHECKED_IN);
       roomService.checkInRoom(bookingEntity.getRoomId());
   }

   @Transactional
   public void checkOut(Long bookingId){
        BookingEntity bookingEntity = getBookingById(bookingId);
        if(!bookingEntity.getBookingStatus().equals(BookingStatus.BOOKED)){
            throw new InvalidBookingInformation("Booking Status is: "  + bookingEntity.getBookingStatus());
        }

        bookingEntity.setBookingStatus(BookingStatus.CHECKED_OUT);
        roomService.checkOutRoom(bookingEntity.getRoomId());
   }

    public List<BookingEntity> filterBookings(
            String customerEmail,
            String customerFirstName,
            String customerLastName,
            Long roomId,
            BookingStatus status,
            LocalDate checkInDate,
            LocalDate checkOutDate
    ) {
        return bookingRepository.findAll().stream()
                .filter(b -> customerEmail == null ||
                        (b.getCustomerEmail() != null && b.getCustomerEmail().equalsIgnoreCase(customerEmail)))
                .filter(b -> customerFirstName == null ||
                        (b.getCustomerFirstName() != null && b.getCustomerFirstName().equalsIgnoreCase(customerFirstName)))
                .filter(b -> customerLastName == null ||
                        (b.getCustomerLastName() != null && b.getCustomerLastName().equalsIgnoreCase(customerLastName)))
                .filter(b -> roomId == null ||
                        (b.getRoomId() != null && b.getRoomId().equals(roomId)))
                .filter(b -> status == null || b.getBookingStatus() == status)
                .filter(b -> checkInDate == null ||
                        (b.getCheckInDate() != null && b.getCheckInDate().equals(checkInDate)))
                .filter(b -> checkOutDate == null ||
                        (b.getCheckOutDate() != null && b.getCheckOutDate().equals(checkOutDate)))
                .toList();
    }


}
