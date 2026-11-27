package com.orderflow.dto;

import com.orderflow.domain.OrderStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
    Long id, String customer, List<String> items,
    BigDecimal total, OrderStatus status, LocalDateTime createdAt
) {}
