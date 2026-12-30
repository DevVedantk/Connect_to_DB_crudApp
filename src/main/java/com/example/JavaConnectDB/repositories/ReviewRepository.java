package com.example.JavaConnectDB.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.JavaConnectDB.schema.Review;

@Repository
public interface ReviewRepository extends JpaRepository<Review,Long>{
     
    public List<Review> findByOrderId(Long productId); 
    public  List<Review> findByProductId(Long orderId); 
}
