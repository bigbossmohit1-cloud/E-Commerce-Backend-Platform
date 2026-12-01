package com.example.ecommerce.product;

import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController @RequestMapping("/api/products")
public class ProductController {
 private final ProductRepository products; public ProductController(ProductRepository products){this.products=products;}
 @GetMapping public Page<ProductResponse> list(@RequestParam(required=false) String q,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size){if(page<0||size<1||size>100)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"page must be nonnegative and size between 1 and 100");return products.searchActive(q==null||q.isBlank()?null:q.trim(),PageRequest.of(page,size,Sort.by("name").ascending())).map(ProductResponse::from);}
 @GetMapping("/{id}") public ProductResponse get(@PathVariable Long id){return ProductResponse.from(products.findByIdAndActiveTrue(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found")));}
 @PostMapping @PreAuthorize("hasRole('ADMIN')") @ResponseStatus(HttpStatus.CREATED) public ProductResponse create(@Valid @RequestBody ProductRequest r){return ProductResponse.from(products.save(new Product(r.name(),r.description(),r.sku(),r.price(),r.stockQuantity())));}
 @PutMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ProductResponse update(@PathVariable Long id,@Valid @RequestBody ProductRequest r){Product p=products.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));p.update(r.name(),r.description(),r.sku(),r.price(),r.stockQuantity(),r.active());return ProductResponse.from(products.save(p));}
 @DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") @ResponseStatus(HttpStatus.NO_CONTENT) public void deactivate(@PathVariable Long id){Product p=products.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));p.update(p.getName(),p.getDescription(),p.getSku(),p.getPrice(),p.getStockQuantity(),false);products.save(p);}
}
