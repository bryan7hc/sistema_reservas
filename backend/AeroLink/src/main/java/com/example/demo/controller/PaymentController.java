// PaymentController.java
package com.example.demo.controller;

import com.example.demo.model.Payment;
import com.example.demo.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "http://localhost:4200")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/booking/{bookingId}")
    public List<Payment> getByBooking(@PathVariable Long bookingId) {
        return paymentService.findByBooking(bookingId);
    }

    @PostMapping
    public Payment create(@RequestParam Long bookingId,
                          @RequestParam BigDecimal amount,
                          @RequestParam String method) {
        return paymentService.createPayment(bookingId, amount, method);
    }
}
