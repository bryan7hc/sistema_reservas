package com.example.demo.service;

import com.example.demo.model.Booking;
import com.example.demo.model.BookingSeat;
import com.example.demo.model.Seat;
import com.example.demo.repository.BookingRepository;
import com.example.demo.repository.BookingSeatRepository;
import com.example.demo.repository.SeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookingSeatService {

    private final BookingSeatRepository bookingSeatRepository;
    private final BookingRepository bookingRepository;
    private final SeatRepository seatRepository;

    public BookingSeatService(BookingSeatRepository bookingSeatRepository,
                              BookingRepository bookingRepository,
                              SeatRepository seatRepository) {
        this.bookingSeatRepository = bookingSeatRepository;
        this.bookingRepository = bookingRepository;
        this.seatRepository = seatRepository;
    }

    public List<BookingSeat> findByBooking(Long bookingId) {
        return bookingSeatRepository.findByBookingId(bookingId);
    }

    /**
     * Asigna una lista de asientos a una reserva.
     * Aquí podrías añadir validaciones extra (que el asiento no esté ya reservado, etc.).
     */
    @Transactional
    public List<BookingSeat> assignSeatsToBooking(Long bookingId,
                                                  List<Long> seatIds) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        List<BookingSeat> result = new ArrayList<>();

        for (Long seatId : seatIds) {
            Seat seat = seatRepository.findById(seatId)
                    .orElseThrow(() -> new RuntimeException("Seat not found"));

            BookingSeat bs = new BookingSeat();
            bs.setBooking(booking);
            bs.setSeat(seat);

            result.add(bookingSeatRepository.save(bs));
        }

        return result;
    }
}
