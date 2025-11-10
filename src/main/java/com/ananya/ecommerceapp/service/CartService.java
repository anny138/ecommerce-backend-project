package com.ananya.ecommerceapp.service;
import com.ananya.ecommerceapp.entity.*;
import com.ananya.ecommerceapp.repository.CartRepository;
import com.ananya.ecommerceapp.repository.ProductRepository;
import com.ananya.ecommerceapp.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Optional;
@Service
public class CartService {
  private final CartRepository cartRepository;
  private final UserRepository userRepository;
  private final ProductRepository productRepository;
  public CartService(CartRepository cartRepository,UserRepository userRepository,ProductRepository productRepository) {
    this.cartRepository = cartRepository;
    this.userRepository = userRepository;
    this.productRepository = productRepository;
  }
  public Cart getCartForUser(String email) {
    User u = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    Optional<Cart> opt = cartRepository.findByUser(u);
    if (opt.isPresent()) return opt.get();
    Cart c = new Cart();
    c.setUser(u);
    c.setTotalPrice(BigDecimal.ZERO);
    return cartRepository.save(c);
  }
  public Cart addToCart(String email,Long productId,int qty) {
    Cart cart = getCartForUser(email);
    Product p = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
    if (p.getStock() < qty) throw new RuntimeException("Not enough stock");
    CartItem found = null;
    for (CartItem ci : cart.getItems()) {
      if (ci.getProduct().getId().equals(p.getId())) { found = ci; break; }
    }
    if (found == null) {
      CartItem ci = new CartItem();
      ci.setProduct(p);
      ci.setQuantity(qty);
      ci.setPrice(p.getPrice().multiply(java.math.BigDecimal.valueOf(qty)));
      cart.getItems().add(ci);
    } else {
      found.setQuantity(found.getQuantity() + qty);
      found.setPrice(p.getPrice().multiply(java.math.BigDecimal.valueOf(found.getQuantity())));
    }
    recalc(cart);
    return cartRepository.save(cart);
  }
  public Cart removeFromCart(String email,Long productId) {
    Cart cart = getCartForUser(email);
    cart.getItems().removeIf(ci -> ci.getProduct().getId().equals(productId));
    recalc(cart);
    return cartRepository.save(cart);
  }
  public Cart updateQuantity(String email,Long productId,int qty) {
    Cart cart = getCartForUser(email);
    for (CartItem ci : cart.getItems()) {
      if (ci.getProduct().getId().equals(productId)) {
        if (qty <= 0) { cart.getItems().remove(ci); break; }
        if (ci.getProduct().getStock() < qty) throw new RuntimeException("Not enough stock");
        ci.setQuantity(qty);
        ci.setPrice(ci.getProduct().getPrice().multiply(java.math.BigDecimal.valueOf(qty)));
        break;
      }
    }
    recalc(cart);
    return cartRepository.save(cart);
  }
  private void recalc(Cart cart) {
    java.math.BigDecimal total = java.math.BigDecimal.ZERO;
    for (CartItem ci : cart.getItems()) { total = total.add(ci.getPrice()); }
    cart.setTotalPrice(total);
  }
  public void clearCart(Cart cart) {
    cart.getItems().clear();
    cart.setTotalPrice(java.math.BigDecimal.ZERO);
    cartRepository.save(cart);
  }
}
