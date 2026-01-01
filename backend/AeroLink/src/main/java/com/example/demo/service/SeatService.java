package com.example.demo.service;

import com.example.demo.model.Aircraft;
import com.example.demo.model.Seat;
import com.example.demo.repository.AircraftRepository;
import com.example.demo.repository.SeatRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SeatService {

    private final SeatRepository seatRepository;
    private final AircraftRepository aircraftRepository;

    public SeatService(SeatRepository seatRepository,
                       AircraftRepository aircraftRepository) {
        this.seatRepository = seatRepository;
        this.aircraftRepository = aircraftRepository;
    }

    public List<Seat> findByAircraft(Long aircraftId) {
        return seatRepository.findByAircraftId(aircraftId);
    }

    /**
     * Método educativo: genera asientos automáticos para un avión,
     * por ejemplo filas 1-20, columnas A-F.
     */
    public List<Seat> generateSeatsForAircraft(Long aircraftId,
                                               int rows,
                                               String[] columns,
                                               String seatClass) {
        Aircraft aircraft = aircraftRepository.findById(aircraftId)
                .orElseThrow(() -> new RuntimeException("Aircraft not found"));

        List<Seat> seats = new ArrayList<>();

        for (int row = 1; row <= rows; row++) {
            for (String col : columns) {
                Seat seat = new Seat();
                seat.setAircraft(aircraft);
                seat.setSeatNumber(row + col); // Ej: "12A"
                seat.setSeatClass(seatClass);
                seats.add(seat);
            }
        }

        return seatRepository.saveAll(seats);
    }
}
