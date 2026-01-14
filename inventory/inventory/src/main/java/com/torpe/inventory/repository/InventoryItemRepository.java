package com.torpe.inventory.repository;

import com.torpe.inventory.domain.entity.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface InventoryItemRepository extends JpaRepository<InventoryItem,Long> {

    @Modifying
    @Query("""
            UPDATE InventoryItem i
            SET i.inventoryItemQuantity = i.inventoryItemQuantity - :qtd
            WHERE i.id = :id 
            AND i.inventoryItemQuantity >= :qtd
            """)
    void reserveItem(@Param("id") Long id, @Param("qtd") int qtd);
}
