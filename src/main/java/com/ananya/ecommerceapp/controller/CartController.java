package com.ananya.ecommerceapp.controller;
import com.ananya.ecommerceapp.entity.Cart;
import com.ananya.ecommerceapp.entity.CartItem;
import com.ananya.ecommerceapp.dto.UserDTO;
import com.ananya.ecommerceapp.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;
@RestController
@RequestMapping("/api/cart")
public class CartController{
  private final CartService cartService;
  public CartController(CartService cartService){
    this.cartService = cartService;
  }
  @GetMapping
  public ResponseEntity<?> getCart(Authentication auth){
    String email = auth.getName();
    Cart cart = cartService.getCartForUser(email);
    return ResponseEntity.ok(cart);
  }
  @PostMapping("/add/{productId}")
  public ResponseEntity<?> addToCart(Authentication auth,@PathVariable Long productId,@RequestParam(defaultValue = "1") int qty){
    try{
      Cart cart = cartService.addToCart(auth.getName(),productId,qty);
      return ResponseEntity.ok(cart);
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(java.util.Map.of("error",e.getMessage()));
    }
  }
  @PutMapping("/update/{productId}")
  public ResponseEntity<?> update(Authentication auth,@PathVariable Long productId,@RequestParam int qty){
    try{
      Cart cart = cartService.updateQuantity(auth.getName(),productId,qty);
      return ResponseEntity.ok(cart);
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(java.util.Map.of("error",e.getMessage()));
    }
  }
  @DeleteMapping("/remove/{productId}")
  public ResponseEntity<?> remove(Authentication auth,@PathVariable Long productId) {
    try {
      Cart cart = cartService.removeFromCart(auth.getName(),productId);
      return ResponseEntity.ok(cart);
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(java.util.Map.of("error",e.getMessage()));
    }
  }
}
