package com.example.ecommerce.order;

import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api")
public class OrderController {
 private final OrderService service;public OrderController(OrderService service){this.service=service;}
 @PostMapping("/orders") @ResponseStatus(HttpStatus.CREATED) public OrderResponse checkout(Authentication auth){return service.checkout(auth.getName());}
 @GetMapping("/orders") public Page<OrderResponse> mine(Authentication auth,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size){return service.mine(auth.getName(),PageRequest.of(Math.max(page,0),Math.min(Math.max(size,1),100),Sort.by("createdAt").descending()));}
 @GetMapping("/orders/{id}") public OrderResponse getMine(Authentication auth,@PathVariable Long id){return service.mineById(auth.getName(),id);}
 @GetMapping("/admin/orders") @PreAuthorize("hasRole('ADMIN')") public Page<OrderResponse> all(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size){return service.all(PageRequest.of(Math.max(page,0),Math.min(Math.max(size,1),100),Sort.by("createdAt").descending()));}
}
