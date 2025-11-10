package com.ananya.ecommerceapp.controller;
import com.ananya.ecommerceapp.entity.Product;
import com.ananya.ecommerceapp.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/products")
public class ProductController{
  private final ProductService productService;
  public ProductController(ProductService productService) { this.productService = productService; }
  @GetMapping
  public ResponseEntity<List<Product>> list(){
    return ResponseEntity.ok(productService.list());
  }
  @GetMapping("/{id}")
  public ResponseEntity<?> get(@PathVariable Long id){
    return productService.get(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
  }
  @PostMapping
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<?> create(@RequestBody Product p){
    Product saved = productService.create(p);
    return ResponseEntity.ok(saved);
  }
  @PutMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Product p) {
    return productService.get(id).map(existing -> {
      existing.setName(p.getName());
      existing.setDescription(p.getDescription());
      existing.setPrice(p.getPrice());
      existing.setStock(p.getStock());
      existing.setCategory(p.getCategory());
      existing.setImageUrl(p.getImageUrl());
      existing.setRating(p.getRating());
      Product updated = productService.update(existing);
      return ResponseEntity.ok(updated);
    }).orElseGet(() -> ResponseEntity.notFound().build());
  }
  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<?> delete(@PathVariable Long id) {
    productService.delete(id);
    return ResponseEntity.ok(java.util.Map.of("deleted", id));
  }
}
