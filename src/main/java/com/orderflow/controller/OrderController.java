package com.orderflow.controller;

import com.orderflow.domain.CustomerOrder;
import com.orderflow.dto.*;
import com.orderflow.service.OrderFacade;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderFacade facade;
    public OrderController(OrderFacade facade) { this.facade = facade; }

    @PostMapping
    public OrderResponse create(@Valid @RequestBody CreateOrderRequest request) {
        return toResponse(facade.create(request));
    }

    @PostMapping("/{id}/pay")
    public OrderResponse pay(@PathVariable Long id, @Valid @RequestBody PayOrderRequest request) {
        return toResponse(facade.pay(id, request.method()));
    }

    @GetMapping("/{id}")
    public OrderResponse findById(@PathVariable Long id) {
        return toResponse(facade.findById(id));
    }

    @GetMapping
    public List<OrderResponse> findAll() {
        return facade.findAll().stream().map(this::toResponse).toList();
    }

    private OrderResponse toResponse(CustomerOrder order) {
        List<String> items = order.getItems().stream()
            .map(i -> i.getProduct().getName() + " x " + i.getQuantity())
            .toList();
        return new OrderResponse(order.getId(), order.getCustomer().getName(),
            items, order.getTotal(), order.getStatus(), order.getCreatedAt());
    }
}
