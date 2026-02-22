package com.bhushan.ecommerce.order_service.repository;

import com.bhushan.ecommerce.order_service.entity.Orders;
import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdersRepository extends JpaRepository<Orders,Long> {
}
