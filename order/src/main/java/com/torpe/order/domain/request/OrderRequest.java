package com.torpe.order.domain.request;

import com.torpe.order.domain.entity.SelectedItem;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record OrderRequest(@NotEmpty List<SelectedItem> selectedItems, @NotNull Long userId) {
}
