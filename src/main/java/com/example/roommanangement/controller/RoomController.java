package com.example.roommanangement.controller;


import com.example.roommanangement.entity.RoomEntity;
import com.example.roommanangement.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/rooms")
public class RoomController {
    private final RoomService roomService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoomEntity createRoom(@RequestBody RoomEntity room){
        return roomService.createRoom(room);
    }

    @PatchMapping("/{id}/maintenance")
    public void updateRoomMaintenance(@PathVariable Long id){
        roomService.markRoomMaintenance(id);
    }

    @PatchMapping("/{id}/available")
    public void finishRoomMaintenance(@PathVariable Long id){
        roomService.finishRoomMaintenance(id);
    }



}
