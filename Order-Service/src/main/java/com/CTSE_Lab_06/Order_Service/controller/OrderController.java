package com.CTSE_Lab_06.Order_Service.controller;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.*;
import com.CTSE_Lab_06.Order_Service.model.Order;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final KafkaTemplate<String, String> kafkaTemplate;

    public OrderController(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping
    public String createOrder(@RequestBody Order order) {
        String orderJson = String.format(
                "{\"orderId\":\"%s\",\"item\":\"%s\",\"quantity\":%d}",
                order.getOrderId(),
                order.getItem(),
                order.getQuantity());
        kafkaTemplate.send("order-topic", orderJson);
        return "Order Created and Event Published";
    }
}
