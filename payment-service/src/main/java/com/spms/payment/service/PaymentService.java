package com.spms.payment.service;

import com.spms.payment.dto.CreatePaymentRequest;
import com.spms.payment.dto.PaymentResponse;
import com.spms.payment.dto.ReceiptResponse;

public interface PaymentService {
    PaymentResponse processPayment(CreatePaymentRequest request);
    PaymentResponse getPaymentById(Long id);
    ReceiptResponse generateReceipt(Long id);
}
