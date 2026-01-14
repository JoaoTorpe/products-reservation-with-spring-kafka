package com.torpe.inventory.service;

import com.torpe.inventory.domain.dto.SelectedItemDTO;
import com.torpe.inventory.repository.InventoryItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InventoryService {

    private InventoryItemRepository inventoryItemRepository;

    public InventoryService(InventoryItemRepository inventoryItemRepository) {
        this.inventoryItemRepository = inventoryItemRepository;
    }


    @Transactional
    public void reserveItems(List<SelectedItemDTO> selectedItems) {
        for (SelectedItemDTO selectedItem : selectedItems) {
            inventoryItemRepository.reserveItem(selectedItem.getItemId(), selectedItem.getQuantity());
        }
    }
}
