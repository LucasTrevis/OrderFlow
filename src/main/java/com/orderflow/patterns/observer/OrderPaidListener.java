package com.orderflow.patterns.observer;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class OrderPaidListener {
    @EventListener
    public void onOrderPaid(OrderPaidEvent event) {
        // Observer: outros componentes podem reagir ao evento sem acoplar o serviço.
        System.out.println("Observer: pedido " + event.orderId() + " foi pago. Notificação simulada.");
    }
}
