package com.example.roommanangement.repository;

import com.example.roommanangement.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<BookingEntity, Long> {
    boolean existsById(long id);
    BookingEntity findById(long id);

}
