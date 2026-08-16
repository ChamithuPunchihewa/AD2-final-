package com.spms.payment.dto;

import com.spms.payment.entity.PaymentStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class ReceiptResponse {
    private String receiptNumber;
    private Long paymentId;
    private Long reservationId;
    private Long userId;
    private BigDecimal amountPaid;
    private String paymentMethod;
    private PaymentStatus status;
    private LocalDateTime paymentDate;
    private String message;
}
