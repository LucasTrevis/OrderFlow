package com.orderflow.service;

import com.orderflow.domain.*;
import com.orderflow.dto.*;
import com.orderflow.patterns.chain.OrderValidationChain;
import com.orderflow.patterns.factory.PaymentStrategyFactory;
import com.orderflow.patterns.observer.OrderPaidEvent;
import com.orderflow.repository.*;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderFacade {
    private final CustomerRepository customers;
    private final ProductRepository products;
    private final OrderRepository orders;
    private final OrderValidationChain validationChain;
    private final PaymentStrategyFactory paymentFactory;
    private final ApplicationEventPublisher events;

    public OrderFacade(CustomerRepository customers, ProductRepository products,
                       OrderRepository orders, OrderValidationChain validationChain,
                       PaymentStrategyFactory paymentFactory, ApplicationEventPublisher events) {
        this.customers = customers;
        this.products = products;
        this.orders = orders;
        this.validationChain = validationChain;
        this.paymentFactory = paymentFactory;
        this.events = events;
    }

    @Transactional
    public CustomerOrder create(CreateOrderRequest request) {
        validationChain.validate(request);

        Customer customer = customers.findById(request.customerId()).orElseThrow();
        List<OrderItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequest itemRequest : request.items()) {
            Product product = products.findById(itemRequest.productId()).orElseThrow();
            product.removeFromStock(itemRequest.quantity());
            items.add(new OrderItem(product, itemRequest.quantity()));
            total = total.add(product.getPrice().multiply(BigDecimal.valueOf(itemRequest.quantity())));
        }

        CustomerOrder order = CustomerOrder.builder()
            .customer(customer).items(items).total(total).build();
        return orders.save(order);
    }

    @Transactional
    public CustomerOrder pay(Long orderId, PaymentMethod method) {
        CustomerOrder order = orders.findById(orderId)
            .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado: " + orderId));
        if (order.getStatus() == OrderStatus.PAID) {
            throw new IllegalArgumentException("Este pedido já foi pago.");
        }
        paymentFactory.get(method).pay(order.getTotal());
        order.markAsPaid();
        events.publishEvent(new OrderPaidEvent(order.getId()));
        return order;
    }

    @Transactional(readOnly = true)
    public CustomerOrder findById(Long id) {
        return orders.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado: " + id));
    }

    @Transactional(readOnly = true)
    public List<CustomerOrder> findAll() {
        return orders.findAll();
    }
}
