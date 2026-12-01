package com.example.ecommerce.cart;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem,Long>{List<CartItem> findByCartId(Long cartId);Optional<CartItem> findByCartIdAndProductId(Long cartId,Long productId);void deleteByCartId(Long cartId);}
