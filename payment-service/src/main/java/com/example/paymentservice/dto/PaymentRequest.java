package com.example.paymentservice.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.math.BigDecimal;

@Data
public class PaymentRequest {

    @NotNull
    private Long userId;

    private Long courseId;

    private Long packageId;

    @NotNull
    @Positive
    private BigDecimal amount;

    private String discountCode;

    @NotNull
    private String paymentMethod;
}
