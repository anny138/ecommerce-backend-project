package com.ananya.ecommerceapp.service;
import com.ananya.ecommerceapp.entity.*;
import com.ananya.ecommerceapp.repository.OrderRepository;
import com.ananya.ecommerceapp.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class OrderService {
  private final OrderRepository orderRepository;
  private final ProductRepository productRepository;
  private final CartService cartService;
  public OrderService(OrderRepository orderRepository,ProductRepository productRepository,CartService cartService) {
    this.orderRepository = orderRepository;
    this.productRepository = productRepository;
    this.cartService = cartService;
  }
  public OrderEntity checkout(String email,String paymentMode) {
    Cart cart = cartService.getCartForUser(email);
    if (cart.getItems().isEmpty()) throw new RuntimeException("Cart is empty");
    OrderEntity order = new OrderEntity();
    order.setUser(cart.getUser());
    order.setOrderDate(LocalDateTime.now());
    order.setOrderStatus("PLACED");
    order.setPaymentStatus("SUCCESS");
    order.setTotalAmount(cart.getTotalPrice());
    order.setItems(cart.getItems().stream().map(ci -> {
      OrderItem oi = new OrderItem();
      oi.setProduct(ci.getProduct());
      oi.setQuantity(ci.getQuantity());
      oi.setPrice(ci.getPrice());
      return oi;
    }).collect(Collectors.toList()));
    for (CartItem ci : cart.getItems()) {
      Product p = ci.getProduct();
      int newStock = p.getStock() - ci.getQuantity();
      if (newStock < 0) throw new RuntimeException("Stock went negative");
      p.setStock(newStock);
      productRepository.save(p);
    }
    OrderEntity saved = orderRepository.save(order);
    cartService.clearCart(cart);
    return saved;
  }
  public Optional<OrderEntity> findById(Long id) {
	    return orderRepository.findById(id);
	}
	public OrderEntity save(OrderEntity order) {
	    return orderRepository.save(order);
	}
}
