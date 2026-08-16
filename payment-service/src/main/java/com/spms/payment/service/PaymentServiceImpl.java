package com.spms.payment.service;

import com.spms.payment.dto.CreatePaymentRequest;
import com.spms.payment.dto.PaymentResponse;
import com.spms.payment.dto.ReceiptResponse;
import com.spms.payment.entity.Payment;
import com.spms.payment.entity.PaymentStatus;
import com.spms.payment.exception.ResourceNotFoundException;
import com.spms.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    @Override
    public PaymentResponse processPayment(CreatePaymentRequest request) {
        log.info("Processing mock payment for reservation: {}", request.getReservationId());

        // Simulate external payment gateway delay or random failure if needed. 
        // Here we just mock a successful transaction.
        PaymentStatus status = PaymentStatus.SUCCESS;
        String txRef = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Payment payment = Payment.builder()
                .reservationId(request.getReservationId())
                .userId(request.getUserId())
                .amount(request.getAmount())
                .paymentMethod(request.getPaymentMethod())
                .transactionReference(txRef)
                .status(status)
                .build();

        Payment savedPayment = paymentRepository.save(payment);
        log.info("Payment processed successfully: {}", savedPayment.getId());

        return mapToResponse(savedPayment);
    }

    @Override
    public PaymentResponse getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));
        return mapToResponse(payment);
    }

    @Override
    public ReceiptResponse generateReceipt(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));

        return ReceiptResponse.builder()
                .receiptNumber("REC-" + payment.getTransactionReference())
                .paymentId(payment.getId())
                .reservationId(payment.getReservationId())
                .userId(payment.getUserId())
                .amountPaid(payment.getAmount())
                .paymentMethod(payment.getPaymentMethod())
                .status(payment.getStatus())
                .paymentDate(payment.getCreatedAt())
                .message("Thank you for using Smart Parking Management System")
                .build();
    }

    private PaymentResponse mapToResponse(Payment payment) {
        return PaymentResponse.builder()
                .id(payment.getId())
                .reservationId(payment.getReservationId())
                .userId(payment.getUserId())
                .amount(payment.getAmount())
                .paymentMethod(payment.getPaymentMethod())
                .transactionReference(payment.getTransactionReference())
                .status(payment.getStatus())
                .createdAt(payment.getCreatedAt())
                .build();
    }
}
