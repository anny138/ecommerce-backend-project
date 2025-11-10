package com.ananya.ecommerceapp.controller;
import com.ananya.ecommerceapp.entity.OrderEntity;
import com.ananya.ecommerceapp.repository.OrderRepository;
import com.ananya.ecommerceapp.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/orders")
public class OrderController{
  private final OrderService orderService;
  private final OrderRepository orderRepository;
  public OrderController(OrderService orderService, OrderRepository orderRepository) {
    this.orderService = orderService;
    this.orderRepository = orderRepository;
  }
  @PostMapping("/checkout")
  public ResponseEntity<?> checkout(Authentication auth, @RequestParam(defaultValue = "CARD") String paymentMode) {
    try {
      OrderEntity order = orderService.checkout(auth.getName(),paymentMode);
      return ResponseEntity.ok(order);
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(java.util.Map.of("error",e.getMessage()));
    }
  }
  @GetMapping
  public ResponseEntity<List<OrderEntity>> list(){
    return ResponseEntity.ok(orderRepository.findAll());
  }
  @GetMapping("/{id}")
  public ResponseEntity<?> get(@PathVariable Long id) {
    return orderRepository.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
  }

}
