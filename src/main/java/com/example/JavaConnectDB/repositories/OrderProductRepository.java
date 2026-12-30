package com.example.JavaConnectDB.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.JavaConnectDB.schema.Order;
// import com.example.JavaConnectDB.schema.Order;
import com.example.JavaConnectDB.schema.OrderProducts;

public interface OrderProductRepository  extends JpaRepository<OrderProducts,Long>{
    
    public List<OrderProducts> findByOrderId(Long id);

     @Query("SELECT op FROM OrderProducts op JOIN FETCH op.product WHERE op.order = :order")
    List<OrderProducts> findByOrderWithProduct(Order order);
}
