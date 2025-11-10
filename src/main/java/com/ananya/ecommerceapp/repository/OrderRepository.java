package com.ananya.ecommerceapp.repository;
import com.ananya.ecommerceapp.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface OrderRepository extends JpaRepository<OrderEntity,Long> {
  List<OrderEntity> findByUserId(Long userId);
}
