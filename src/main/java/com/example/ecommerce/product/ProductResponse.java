package com.example.ecommerce.product;

import java.math.BigDecimal;
import java.time.Instant;

public record ProductResponse(Long id,String name,String description,String sku,BigDecimal price,int stockQuantity,boolean active,Instant createdAt) {static ProductResponse from(Product p){return new ProductResponse(p.getId(),p.getName(),p.getDescription(),p.getSku(),p.getPrice(),p.getStockQuantity(),p.isActive(),p.getCreatedAt());}}
