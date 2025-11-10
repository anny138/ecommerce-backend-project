package com.ananya.ecommerceapp.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
@Entity
public class Cart {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @OneToOne
  private User user;
  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
  private List<CartItem> items = new ArrayList<>();
  private BigDecimal totalPrice = BigDecimal.ZERO;
  public Cart() {}
  public Long getId() { 
	  return id; 
	  }
  public void setId(Long id) { 
	  this.id = id; 
	  }
  public User getUser() { 
	  return user;
	  }
  public void setUser(User user) { 
	  this.user = user; 
	  }
  public List<CartItem> getItems() { 
	  return items; 
	  }
  public void setItems(List<CartItem> items) { 
	  this.items = items; 
	  }
  public BigDecimal getTotalPrice() { 
	  return totalPrice; 
	  }
  public void setTotalPrice(BigDecimal totalPrice) { 
	  this.totalPrice = totalPrice; 
	  }
}
