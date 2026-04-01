package com.nosarov.warehouse.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
@Data
public class ItemDTO {

    private Long id;

    private String name;

    private BigDecimal price;

    private LocalDateTime receivedAt;
}
