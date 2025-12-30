package com.torpe.inventory.domain.entity;

import jakarta.persistence.*;

@Entity(name = "INVENTORY_ITEM")
public class InventoryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "INVENTORY_ITEM_NAME")
    private String inventoryItemName;

    @Column(name = "INVENTORY_ITEM_QUANTITY")
    private int inventoryItemQuantity;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInventoryItemName() {
        return inventoryItemName;
    }

    public void setInventoryItemName(String inventoryItemName) {
        this.inventoryItemName = inventoryItemName;
    }

    public int getInventoryItemQuantity() {
        return inventoryItemQuantity;
    }

    public void setInventoryItemQuantity(int inventoryItemQuantity) {
        this.inventoryItemQuantity = inventoryItemQuantity;
    }
}
