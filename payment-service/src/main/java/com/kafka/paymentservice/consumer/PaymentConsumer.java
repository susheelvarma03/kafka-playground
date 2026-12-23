package com.kafka.paymentservice.consumer;

import com.kafka.paymentservice.model.OrderEvent;
import org.apache.kafka.clients.consumer.ConsumerRecord;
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
    public void consumeOrder(ConsumerRecord<String, String> record) {

        OrderEvent orderEvent =
                objectMapper.readValue(record.value(), OrderEvent.class);

        System.out.println("Consumer Thread: " + Thread.currentThread().getName());
        System.out.println("Topic: " + record.topic());
        System.out.println("Partition: " + record.partition());
        System.out.println("Offset: " + record.offset());
        System.out.println("Key: " + record.key());

        System.out.println("Order ID:" + orderEvent.getOrderId());
        System.out.println("Product:" + orderEvent.getProduct());
        System.out.println("Amount:" + orderEvent.getAmount());
        System.out.println("Status:" + orderEvent.getStatus());
    }
}
