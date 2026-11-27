package com.orderflow.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customer_orders")
public class CustomerOrder {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private Customer customer;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "order_id")
    private List<OrderItem> items = new ArrayList<>();
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;
    private LocalDateTime createdAt;

    protected CustomerOrder() {}

    private CustomerOrder(Builder builder) {
        this.customer = builder.customer;
        this.items = new ArrayList<>(builder.items);
        this.total = builder.total;
        this.status = OrderStatus.CREATED;
        this.createdAt = LocalDateTime.now();
    }

    public static Builder builder() { return new Builder(); }

    public void markAsPaid() { this.status = OrderStatus.PAID; }

    public static class Builder {
        private Customer customer;
        private List<OrderItem> items = new ArrayList<>();
        private BigDecimal total;

        public Builder customer(Customer customer) { this.customer = customer; return this; }
        public Builder items(List<OrderItem> items) { this.items = items; return this; }
        public Builder total(BigDecimal total) { this.total = total; return this; }
        public CustomerOrder build() { return new CustomerOrder(this); }
    }

    public Long getId() { return id; }
    public Customer getCustomer() { return customer; }
    public List<OrderItem> getItems() { return items; }
    public BigDecimal getTotal() { return total; }
    public OrderStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
