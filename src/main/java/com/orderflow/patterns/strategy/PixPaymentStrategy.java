package com.orderflow.patterns.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component("PIX")
public class PixPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(BigDecimal amount) {
        // Simulação: em produção, integrar com um provedor de pagamentos.
        System.out.println("Pagamento PIX simulado: R$ " + amount);
    }
}
