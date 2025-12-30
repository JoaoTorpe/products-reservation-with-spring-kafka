package com.torpe.order.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.torpe.common.integration.EventPublisher;
import com.torpe.common.integration.event.KafkaEvent;
import com.torpe.order.domain.entity.Order;
import com.torpe.order.domain.enums.OrderStatus;
import com.torpe.order.domain.request.OrderRequest;

import com.torpe.order.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

    private final static String RESERVE_ORDER = "RESERVE_ORDER";

    private final OrderRepository repository;
    private final EventPublisher<KafkaEvent> eventPublisher;
    private final ObjectMapper objectMapper;

    public OrderService(OrderRepository repository, EventPublisher<KafkaEvent> eventPublisher, ObjectMapper objectMapper) {
        this.eventPublisher = eventPublisher;
        this.repository = repository;
        this.objectMapper = objectMapper;
    }


    public void createOrder(OrderRequest orderRequest) throws JsonProcessingException {
        logger.info("Order request selected items: {}", orderRequest.selectedItems());
        Order order = new Order();
        order.setCustomerId(orderRequest.userId());
        order.setSelectedItems(orderRequest.selectedItems());
        order.setStatus(OrderStatus.PENDING);
        repository.save(order);
        reserveOrderItems(order);
    }

    public void updateOrderStatus(Order order, OrderStatus orderStatus){

    }

    public void sendOrderToPayment(){

    }

    private void reserveOrderItems(Order order) throws JsonProcessingException {
        KafkaEvent event = new KafkaEvent();
        event.setKey(String.valueOf(Integer.valueOf(Math.toIntExact(order.getCustomerId()))));
        event.setTopic(RESERVE_ORDER);
        event.setValue(order.getSelectedItems());
        eventPublisher.publishEvent(event);
    }




}
