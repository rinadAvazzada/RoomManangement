package com.example.roommanangement.entity;

import com.example.roommanangement.enums.RoomStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "rooms")
@Data
public class RoomEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roomId;
    private Integer roomCapacity;

    @Enumerated(EnumType.STRING)
    private RoomStatus roomStatus = RoomStatus.Available;
}
