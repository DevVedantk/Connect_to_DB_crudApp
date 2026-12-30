package com.example.JavaConnectDB.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.JavaConnectDB.schema.Order;

public interface OrderRepository extends JpaRepository<Order,Long> {
    
}
