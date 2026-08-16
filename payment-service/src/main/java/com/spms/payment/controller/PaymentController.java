package com.spms.payment.controller;

import com.spms.payment.dto.CreatePaymentRequest;
import com.spms.payment.dto.PaymentResponse;
import com.spms.payment.dto.ReceiptResponse;
import com.spms.payment.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentResponse> processPayment(@Valid @RequestBody CreatePaymentRequest request) {
        return new ResponseEntity<>(paymentService.processPayment(request), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> getPaymentById(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }

    @GetMapping("/{id}/receipt")
    public ResponseEntity<ReceiptResponse> generateReceipt(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.generateReceipt(id));
    }
}
