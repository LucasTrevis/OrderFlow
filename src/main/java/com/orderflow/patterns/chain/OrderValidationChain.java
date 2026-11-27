package com.orderflow.patterns.chain;

import com.orderflow.dto.CreateOrderRequest;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class OrderValidationChain {
    private final List<OrderValidation> validations;

    public OrderValidationChain(List<OrderValidation> validations) {
        this.validations = validations;
    }

    public void validate(CreateOrderRequest request) {
        validations.forEach(validation -> validation.validate(request));
    }
}
