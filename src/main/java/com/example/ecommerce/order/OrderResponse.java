package com.example.ecommerce.order;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderResponse(Long id,String status,BigDecimal total,Instant createdAt,List<Line> items) {public record Line(String productName,BigDecimal unitPrice,int quantity) {} static OrderResponse from(Order o){return new OrderResponse(o.getId(),o.getStatus().name(),o.getTotal(),o.getCreatedAt(),o.getItems().stream().map(i->new Line(i.getProductName(),i.getUnitPrice(),i.getQuantity())).toList());}}
