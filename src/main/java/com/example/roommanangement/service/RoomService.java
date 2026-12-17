package com.example.roommanangement.service;


import com.example.roommanangement.Exceptions.InvalidBookingInformation;
import com.example.roommanangement.Exceptions.RoomNotFoundException;
import com.example.roommanangement.entity.BookingEntity;
import com.example.roommanangement.entity.RoomEntity;
import com.example.roommanangement.enums.RoomStatus;
import com.example.roommanangement.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class RoomService {
    private final RoomRepository roomRepository;


    public RoomEntity createRoom(RoomEntity roomEntity) {
        roomEntity.setRoomStatus(RoomStatus.Available);
        return roomRepository.save(roomEntity);
    }

    public List<RoomEntity> getAllRooms(){
        return roomRepository.findAll();
    }

    public RoomEntity getRoomById(Long id){
        return roomRepository.findById(id).orElseThrow(() -> new RoomNotFoundException("Room is not found"));
    }

    public void checkInRoom(Long id){
        var room = getRoomById(id);
        if(!room.getRoomStatus().equals(RoomStatus.Available)){
            throw new IllegalStateException("Room is not available");
        }

        room.setRoomStatus(RoomStatus.Occupied);
    }

    public void checkOutRoom(Long id){
        var room = getRoomById(id);
        if(room.getRoomStatus().equals(RoomStatus.Occupied)){
            throw new IllegalStateException("Room is not occupied");
        }

        room.setRoomStatus(RoomStatus.Available);
    }



    public void checkRoomAvailability(BookingEntity bookingEntity){
        RoomEntity roomEntity = getRoomById(bookingEntity.getRoomId());
        if(roomEntity.getRoomCapacity() < bookingEntity.getNumberOfGuests()){
            throw new InvalidBookingInformation("Room capacity is less than number of guests");
        }

    }

    public void markRoomMaintenance(Long Id){
        var room =  getRoomById(Id);
        if(room.getRoomStatus().equals(RoomStatus.Occupied)){
            throw new IllegalStateException("Room is occupied");
        }
        room.setRoomStatus(RoomStatus.Maintenance);
    }

    public void finishRoomMaintenance(Long Id){
        var room =  getRoomById(Id);
        if(!room.getRoomStatus().equals(RoomStatus.Maintenance)){
            throw new IllegalStateException("Room is not under maintenance");
        }
        room.setRoomStatus(RoomStatus.Available);
    }

}
