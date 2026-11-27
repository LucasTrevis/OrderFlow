package com.orderflow.patterns.chain;

import com.orderflow.dto.CreateOrderRequest;
import com.orderflow.repository.CustomerRepository;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class CustomerExistsValidation implements OrderValidation {
    private final CustomerRepository customers;

    public CustomerExistsValidation(CustomerRepository customers) {
        this.customers = customers;
    }

    @Override
    public void validate(CreateOrderRequest request) {
        if (!customers.existsById(request.customerId())) {
            throw new IllegalArgumentException("Cliente não encontrado: " + request.customerId());
        }
    }
}
