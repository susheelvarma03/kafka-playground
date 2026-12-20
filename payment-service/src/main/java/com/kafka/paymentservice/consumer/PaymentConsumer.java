package com.kafka.paymentservice.consumer;

import com.kafka.paymentservice.model.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
public class PaymentConsumer {

    private final ObjectMapper objectMapper;

    public PaymentConsumer(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "order-events")
    public void consumeOrder(String message){

        OrderEvent orderEvent = objectMapper.readValue(message, OrderEvent.class);

        System.out.println("Order ID:" + orderEvent.getOrderId());
        System.out.println("Product:" + orderEvent.getProduct());
        System.out.println("Amount:" + orderEvent.getAmount());
        System.out.println("Status:" + orderEvent.getStatus());
    }
}
