package com.example.JavaConnectDB.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.JavaConnectDB.schema.Product;

public interface ProductRepository extends JpaRepository<Product,Long>{

    // here we can write new function if we want some custome way of fetching data 
    // let's say we want to fetch data by category from db

    // public List<Product> findByCategory(String category);
    // like this here jpa will write select * from products where category="whatever category it is";
    // here just we have to follow function name convention by jpa
    
}
