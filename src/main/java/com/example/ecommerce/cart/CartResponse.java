package com.example.ecommerce.cart;

import java.math.BigDecimal;
import java.util.List;

public record CartResponse(List<CartLine> items,BigDecimal total) {public record CartLine(Long productId,String name,String sku,BigDecimal unitPrice,int quantity,BigDecimal lineTotal) {}}
