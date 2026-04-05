package com.nosarov.warehouse.service;

import com.nosarov.warehouse.entity.Product;
import com.nosarov.warehouse.exception.ProductNotFoundException;
import com.nosarov.warehouse.model.ProductDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final ItemRepository repository;

    public ProductDTO getItem(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Item not found: " + id));

        return mapToDTO(product);
    }

    private ProductDTO mapToDTO(Product product) {
        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .receivedAt(product.getReceivedAt())
                .build();
    }
}
