package com.ananya.ecommerceapp.repository;
import com.ananya.ecommerceapp.entity.Cart;
import com.ananya.ecommerceapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface CartRepository extends JpaRepository<Cart,Long> {
  Optional<Cart> findByUser(User user);
}
