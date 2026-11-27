package com.orderflow.patterns.factory;

import com.orderflow.domain.PaymentMethod;
import com.orderflow.patterns.strategy.PaymentStrategy;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class PaymentStrategyFactory {
    private final Map<String, PaymentStrategy> strategies;

    public PaymentStrategyFactory(Map<String, PaymentStrategy> strategies) {
        this.strategies = strategies;
    }

    public PaymentStrategy get(PaymentMethod method) {
        PaymentStrategy strategy = strategies.get(method.name());
        if (strategy == null) {
            throw new IllegalArgumentException("Forma de pagamento não suportada: " + method);
        }
        return strategy;
    }
}
