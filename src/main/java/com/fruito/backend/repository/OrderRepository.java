package com.fruito.backend.repository;

import com.fruito.backend.model.Order;
import com.fruito.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
}
