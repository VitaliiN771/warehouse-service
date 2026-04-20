package com.nosarov.warehouse.service;

import com.nosarov.warehouse.entity.Product;
import com.nosarov.warehouse.exception.ProductNotFoundException;
import com.nosarov.warehouse.model.ProductDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final ProductRepository repository;

    public ProductDTO getProductById(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found: " + id));

        return mapToDTO(product);
    }

    public Page<ProductDTO> getProducts(Pageable pageable) {
        return repository.findAll(pageable).map(this::mapToDTO);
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
