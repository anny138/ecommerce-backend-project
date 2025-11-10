package com.ananya.ecommerceapp.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "orders")
public class OrderEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne
  private User user;
  private BigDecimal totalAmount;
  private LocalDateTime orderDate;
  private String paymentStatus;
  private String orderStatus;
  @OneToMany(cascade = CascadeType.ALL)
  private List<OrderItem> items = new ArrayList<>();
  public OrderEntity() {}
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
  public BigDecimal getTotalAmount() { 
	  return totalAmount; 
	  }
  public void setTotalAmount(BigDecimal totalAmount) {
	  this.totalAmount = totalAmount; 
	  }
  public LocalDateTime getOrderDate() { 
	  return orderDate; 
	  }
  public void setOrderDate(LocalDateTime orderDate) { 
	  this.orderDate = orderDate; 
	  }
  public String getPaymentStatus() { 
	  return paymentStatus; 
	  }
  public void setPaymentStatus(String paymentStatus) { 
	  this.paymentStatus = paymentStatus; 
	  }
  public String getOrderStatus() { 
	  return orderStatus; 
	  }
  public void setOrderStatus(String orderStatus) { 
	  this.orderStatus = orderStatus; 
	  }
  public List<OrderItem> getItems() { 
	  return items; 
	  }
  public void setItems(List<OrderItem> items) { 
	  this.items = items; 
	  }
}
