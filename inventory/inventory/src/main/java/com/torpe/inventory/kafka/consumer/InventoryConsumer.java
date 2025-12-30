package com.torpe.inventory.kafka.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.torpe.inventory.domain.dto.SelectedItemDTO;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class InventoryConsumer {

    private ObjectMapper objectMapper;

    public InventoryConsumer(ObjectMapper objectMapper){
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "RESERVE_ORDER", groupId = "inventory-group")
    public void reserveOrder(String message) throws JsonProcessingException {
        List<SelectedItemDTO> selectedItemsDTO = objectMapper.readValue(message, new TypeReference<List<SelectedItemDTO>>() {});
       for (SelectedItemDTO selectedItemDTO : selectedItemsDTO) {
           System.out.println(selectedItemDTO.getItemId());

       }
    }

}
