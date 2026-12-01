package com.example.ecommerce.cart;

import com.example.ecommerce.product.*;
import com.example.ecommerce.user.*;
import jakarta.transaction.Transactional;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.*;

@Service
public class CartService {
 private final CartRepository carts; private final CartItemRepository items; private final ProductRepository products; private final UserRepository users;
 public CartService(CartRepository carts,CartItemRepository items,ProductRepository products,UserRepository users){this.carts=carts;this.items=items;this.products=products;this.users=users;}
 @Transactional public CartResponse view(String email){Cart c=cart(email);return response(c);}
 @Transactional public CartResponse add(String email,AddCartItemRequest request){Cart c=cart(email);Product p=products.findByIdAndActiveTrue(request.productId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));if(request.quantity()>p.getStockQuantity())throw new ResponseStatusException(HttpStatus.CONFLICT,"Requested quantity exceeds available stock");CartItem item=items.findByCartIdAndProductId(c.getId(),p.getId()).orElseGet(()->new CartItem(c,p,0));int quantity=item.getQuantity()+request.quantity();if(quantity>p.getStockQuantity())throw new ResponseStatusException(HttpStatus.CONFLICT,"Cart quantity exceeds available stock");item.setQuantity(quantity);items.save(item);return response(c);}
 @Transactional public void remove(String email,Long productId){Cart c=cart(email);CartItem item=items.findByCartIdAndProductId(c.getId(),productId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Cart item not found"));items.delete(item);}
 private Cart cart(String email){var user=users.findByEmail(email).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));return carts.findByUserId(user.getId()).orElseGet(()->carts.save(new Cart(user)));}
 private CartResponse response(Cart cart){List<CartResponse.CartLine> lines=items.findByCartId(cart.getId()).stream().map(i->new CartResponse.CartLine(i.getProduct().getId(),i.getProduct().getName(),i.getProduct().getSku(),i.getProduct().getPrice(),i.getQuantity(),i.getProduct().getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))).toList();BigDecimal total=lines.stream().map(CartResponse.CartLine::lineTotal).reduce(BigDecimal.ZERO,BigDecimal::add);return new CartResponse(lines,total);}
}
