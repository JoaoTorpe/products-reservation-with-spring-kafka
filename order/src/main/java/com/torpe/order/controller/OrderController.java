package com.torpe.order.controller;

import com.torpe.order.domain.request.OrderRequest;
import com.torpe.order.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

    @Autowired
    private OrderService orderService;

    @PostMapping
    public void makeOrder(@RequestBody OrderRequest request) {
        try {
            logger.info("Received order request: {}", request);
            orderService.createOrder(request);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
