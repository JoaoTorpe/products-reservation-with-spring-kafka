package com.torpe.inventory.kafka.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.torpe.inventory.domain.dto.SelectedItemDTO;
import com.torpe.inventory.service.InventoryService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class InventoryConsumer {

    private InventoryService inventoryService;
    private ObjectMapper objectMapper;

    public InventoryConsumer(ObjectMapper objectMapper, InventoryService inventoryService) {
        this.objectMapper = objectMapper;
        this.inventoryService = inventoryService;
    }

    @KafkaListener(topics = "RESERVE_ORDER", groupId = "inventory-group")
    public void reserveOrder(String message) throws JsonProcessingException {
        List<SelectedItemDTO> selectedItemsDTO = objectMapper.readValue(message, new TypeReference<List<SelectedItemDTO>>() {});
        inventoryService.reserveItems(selectedItemsDTO);
    }

}
