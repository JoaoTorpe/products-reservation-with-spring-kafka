package com.torpe.order.kafka.producer;

import com.torpe.common.integration.EventPublisher;
import com.torpe.common.integration.event.KafkaEvent;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderKafkaProducer implements EventPublisher<KafkaEvent> {

    @Autowired
    private KafkaTemplate<String,Object> kafkaTemplate;

    @Override
    public void publishEvent(KafkaEvent event) {
        ProducerRecord<String, Object> record = new ProducerRecord<>(event.getTopic(), event.getKey(), event.getValue());
        kafkaTemplate.send(record);
    }
}