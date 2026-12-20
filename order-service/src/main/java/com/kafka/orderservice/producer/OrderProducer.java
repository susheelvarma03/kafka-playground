package com.kafka.orderservice.producer;

import com.kafka.orderservice.model.OrderEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
public class OrderProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public OrderProducer(KafkaTemplate<String, String> kafkaTemplate,ObjectMapper objectMapper){
        this.kafkaTemplate=kafkaTemplate;
        this.objectMapper=objectMapper;
    }

    public void publishOrder(OrderEvent orderEvent){

        String message=objectMapper.writeValueAsString(orderEvent);

        kafkaTemplate.send(
                "order-events",
                orderEvent.getOrderId(),
                message
        );
    }


}
