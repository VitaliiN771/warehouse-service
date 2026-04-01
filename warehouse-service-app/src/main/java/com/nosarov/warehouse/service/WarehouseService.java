package com.nosarov.warehouse.service;

import com.nosarov.warehouse.entity.Item;
import com.nosarov.warehouse.model.ItemDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final ItemRepository repository;

    public ItemDTO getItem(Long id) {
        return mapToDTO(repository.getReferenceById(id));
    }

    private ItemDTO mapToDTO(Item item) {
        return ItemDTO.builder()
                .id(item.getId())
                .name(item.getName())
                .price(item.getPrice())
                .receivedAt(item.getReceivedAt())
                .build();
    }
}
