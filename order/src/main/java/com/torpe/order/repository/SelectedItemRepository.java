package com.torpe.order.repository;

import com.torpe.order.domain.entity.SelectedItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SelectedItemRepository extends JpaRepository<SelectedItem, Long> {
}
