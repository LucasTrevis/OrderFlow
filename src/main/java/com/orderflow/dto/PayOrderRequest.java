package com.orderflow.dto;

import com.orderflow.domain.PaymentMethod;
import jakarta.validation.constraints.NotNull;

public record PayOrderRequest(@NotNull PaymentMethod method) {}
