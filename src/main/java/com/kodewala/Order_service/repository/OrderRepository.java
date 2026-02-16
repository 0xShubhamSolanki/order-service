package com.kodewala.Order_service.repository;

import com.kodewala.Order_service.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}