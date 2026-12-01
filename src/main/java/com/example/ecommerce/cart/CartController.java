package com.example.ecommerce.cart;

import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/cart")
public class CartController {
 private final CartService service; public CartController(CartService service){this.service=service;}
 @GetMapping public CartResponse view(Authentication auth){return service.view(auth.getName());}
 @PostMapping("/items") public CartResponse add(Authentication auth,@Valid @RequestBody AddCartItemRequest request){return service.add(auth.getName(),request);}
 @DeleteMapping("/items/{productId}") @ResponseStatus(HttpStatus.NO_CONTENT) public void remove(Authentication auth,@PathVariable Long productId){service.remove(auth.getName(),productId);}
}
