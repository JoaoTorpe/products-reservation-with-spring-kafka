package com.torpe.inventory.service;

import com.torpe.inventory.domain.dto.SelectedItemDTO;
import com.torpe.inventory.domain.entity.InventoryItem;
import com.torpe.inventory.repository.InventoryItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    private InventoryItemRepository inventoryItemRepository;

    public InventoryService(InventoryItemRepository inventoryItemRepository) {
        this.inventoryItemRepository = inventoryItemRepository;
    }

    // TODO Ajustar logica para lidar com casos onde apenas alguns itens não estão disponiveis
    public void reserveItems(List<SelectedItemDTO> selectedItems) {
        for (SelectedItemDTO selectedItem : selectedItems) {
            InventoryItem inventoryItem = inventoryItemRepository.findById(selectedItem.getItemId()).orElseThrow(() -> new RuntimeException("Item not found"));
            if (inventoryItem.getInventoryItemQuantity() < selectedItem.getQuantity()) {
                throw new RuntimeException("Insufficient inventory for item ID: " + selectedItem.getItemId());
            } else {
                inventoryItem.setInventoryItemQuantity(inventoryItem.getInventoryItemQuantity() - selectedItem.getQuantity());
                inventoryItemRepository.save(inventoryItem);
            }
        }

    }
}
