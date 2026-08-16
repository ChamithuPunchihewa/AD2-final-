package com.spms.payment.dto;

import com.spms.payment.entity.PaymentStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class PaymentResponse {
    private Long id;
    private Long reservationId;
    private Long userId;
    private BigDecimal amount;
    private String paymentMethod;
    private String transactionReference;
    private PaymentStatus status;
    private LocalDateTime createdAt;
}
