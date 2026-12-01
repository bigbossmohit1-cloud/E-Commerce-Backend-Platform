package com.example.ecommerce.order;

import com.example.ecommerce.cart.*;
import com.example.ecommerce.product.Product;
import com.example.ecommerce.user.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {
 private final OrderRepository orders;private final CartRepository carts;private final CartItemRepository cartItems;private final UserRepository users;
 public OrderService(OrderRepository orders,CartRepository carts,CartItemRepository cartItems,UserRepository users){this.orders=orders;this.carts=carts;this.cartItems=cartItems;this.users=users;}
 @Transactional public OrderResponse checkout(String email){var user=users.findByEmail(email).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));var cart=carts.findByUserId(user.getId()).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Cart is empty"));List<CartItem> lines=cartItems.findByCartId(cart.getId());if(lines.isEmpty())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Cart is empty");BigDecimal total=BigDecimal.ZERO;for(CartItem line:lines){Product p=line.getProduct();if(!p.isActive()||line.getQuantity()>p.getStockQuantity())throw new ResponseStatusException(HttpStatus.CONFLICT,"Product unavailable or insufficient stock: "+p.getName());total=total.add(p.getPrice().multiply(BigDecimal.valueOf(line.getQuantity())));}Order order=new Order(user,total);for(CartItem line:lines){Product p=line.getProduct();p.reduceStock(line.getQuantity());order.addItem(new OrderItem(order,p,p.getName(),p.getPrice(),line.getQuantity()));}Order saved=orders.save(order);cartItems.deleteByCartId(cart.getId());return OrderResponse.from(saved);}
 @Transactional public Page<OrderResponse> mine(String email,Pageable pageable){var user=users.findByEmail(email).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));return orders.findByUserId(user.getId(),pageable).map(OrderResponse::from);}
 @Transactional public OrderResponse mineById(String email,Long id){Order o=orders.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));if(!o.getUser().getEmail().equals(email))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found");return OrderResponse.from(o);}
 @Transactional public Page<OrderResponse> all(Pageable pageable){return orders.findAll(pageable).map(OrderResponse::from);}
}
