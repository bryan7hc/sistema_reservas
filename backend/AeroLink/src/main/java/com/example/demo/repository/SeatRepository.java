package com.example.demo.repository;

import com.example.demo.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    // Buscar todos los asientos de un avión
    List<Seat> findByAircraftId(Long aircraftId);
}
