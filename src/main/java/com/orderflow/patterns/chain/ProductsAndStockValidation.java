package com.orderflow.patterns.chain;

import com.orderflow.dto.CreateOrderRequest;
import com.orderflow.repository.ProductRepository;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class ProductsAndStockValidation implements OrderValidation {
    private final ProductRepository products;

    public ProductsAndStockValidation(ProductRepository products) {
        this.products = products;
    }

    @Override
    public void validate(CreateOrderRequest request) {
        request.items().forEach(item -> {
            var product = products.findById(item.productId())
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado: " + item.productId()));
            if (product.getStock() < item.quantity()) {
                throw new IllegalArgumentException("Estoque insuficiente para: " + product.getName());
            }
        });
    }
}
