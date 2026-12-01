package com.example.ecommerce.cart;

import jakarta.validation.constraints.*;

public record AddCartItemRequest(@NotNull @Positive Long productId,@Min(1) @Max(100) int quantity) {}
