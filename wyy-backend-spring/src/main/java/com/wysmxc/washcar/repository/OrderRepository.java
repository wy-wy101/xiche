package com.wysmxc.washcar.repository;

import com.wysmxc.washcar.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserIdOrderByCreateTimeDesc(Long userId);

    boolean existsByIdAndUserId(Long orderId, Long userId);
}







