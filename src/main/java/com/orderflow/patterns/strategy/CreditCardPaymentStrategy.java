package com.orderflow.patterns.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component("CREDIT_CARD")
public class CreditCardPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(BigDecimal amount) {
        // Simulação: nunca armazenar dados de cartão diretamente nesta API.
        System.out.println("Pagamento com cartão simulado: R$ " + amount);
    }
}
