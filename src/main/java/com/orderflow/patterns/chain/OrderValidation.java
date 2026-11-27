package com.orderflow.patterns.chain;

import com.orderflow.dto.CreateOrderRequest;

public interface OrderValidation {
    void validate(CreateOrderRequest request);
}
