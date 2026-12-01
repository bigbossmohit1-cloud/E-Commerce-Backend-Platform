package com.example.ecommerce.product;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(@NotBlank @Size(max=180) String name,@Size(max=10000) String description,@NotBlank @Size(max=80) String sku,@NotNull @DecimalMin("0.01") @Digits(integer=10,fraction=2) BigDecimal price,@Min(0) int stockQuantity,boolean active) {}
