package com.agriculture.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.agriculture.entity.Payments;
import com.agriculture.service.PaymentsService;

@RestController
@RequestMapping("/api/payments")
public class PaymentsController {

    @Autowired
    private PaymentsService paymentService;

    @PostMapping
    public Payments savePayment(@RequestBody Payments payment) {
        return paymentService.savePayment(payment);
    }

    @GetMapping
    public List<Payments> getAllPayments() {
        return paymentService.getAllPayments();
    }

    @GetMapping("/{id}")
    public Payments getPaymentById(@PathVariable Integer id) {
        return paymentService.getPaymentById(id);
    }

    @DeleteMapping("/{id}")
    public String deletePayment(@PathVariable Integer id) {
        paymentService.deletePayment(id);
        return "Payment deleted successfully";
    }
}