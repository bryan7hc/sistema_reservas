package com.example.demo.controller;

import com.example.demo.model.BookingSeat;
import com.example.demo.model.Seat;
import com.example.demo.service.BookingSeatService;
import com.example.demo.service.SeatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seats")
@CrossOrigin(origins = "http://localhost:4200")
public class SeatController {

    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    @GetMapping("/aircraft/{aircraftId}")
    public List<Seat> getByAircraft(@PathVariable Long aircraftId) {
        return seatService.findByAircraft(aircraftId);
    }

    @PostMapping("/aircraft/{aircraftId}/generate")
    public List<Seat> generateForAircraft(@PathVariable Long aircraftId) {
        // Ejemplo educativo: filas 1-20, columnas A-F
        String[] cols = {"A", "B", "C", "D", "E", "F"};
        return seatService.generateSeatsForAircraft(aircraftId, 20, cols, "ECONOMY");
    }
}

@RestController
@RequestMapping("/api/booking-seats")
@CrossOrigin(origins = "http://localhost:4200")
class BookingSeatController {

    private final BookingSeatService bookingSeatService;

    public BookingSeatController(BookingSeatService bookingSeatService) {
        this.bookingSeatService = bookingSeatService;
    }

    @GetMapping("/booking/{bookingId}")
    public List<BookingSeat> getByBooking(@PathVariable Long bookingId) {
        return bookingSeatService.findByBooking(bookingId);
    }

    @PostMapping("/booking/{bookingId}")
    public List<BookingSeat> assignSeats(@PathVariable Long bookingId,
                                         @RequestBody List<Long> seatIds) {
        return bookingSeatService.assignSeatsToBooking(bookingId, seatIds);
    }
}
