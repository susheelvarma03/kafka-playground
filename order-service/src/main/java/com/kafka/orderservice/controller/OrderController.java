package com.kafka.orderservice.controller;

import com.kafka.orderservice.model.OrderEvent;
import com.kafka.orderservice.producer.OrderProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer){
        this.orderProducer=orderProducer;
    }

    @PostMapping
    public String placeOrder(@RequestBody OrderEvent orderEvent){

        orderProducer.publishOrder(orderEvent);

        return "Order event submitted successfully";
    }
}
