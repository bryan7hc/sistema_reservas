// FlightService.java
package com.example.demo.service;

import com.example.demo.model.Flight;
import com.example.demo.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FlightService {

    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public List<Flight> findAll() {
        return flightRepository.findAll();
    }

    public Flight save(Flight flight) {
        return flightRepository.save(flight);
    }

    public List<Flight> search(String originCode,
                               String destinationCode,
                               LocalDateTime date) {
        LocalDateTime start = date.withHour(0).withMinute(0);
        LocalDateTime end = date.withHour(23).withMinute(59);
        return flightRepository
                .findByOriginCodeAndDestinationCodeAndDepartureTimeBetween(
                        originCode, destinationCode, start, end);
    }
}
