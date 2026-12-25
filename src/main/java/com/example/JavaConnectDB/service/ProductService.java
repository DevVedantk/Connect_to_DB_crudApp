package com.example.JavaConnectDB.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.JavaConnectDB.dtos.ProductDTO;
import com.example.JavaConnectDB.repositories.ProductRepository;
import com.example.JavaConnectDB.schema.Product;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class ProductService {
         
    
   private final ProductRepository productrepo;

    public List<Product> getAllProducts(){
        return productrepo.findAll();
    }

    public void deleteProduct(Long id){
         productrepo.deleteById(id);
    }

    public Product createProduct(ProductDTO productdto){
      Product newproduct=Product.builder()
       .title(productdto.getTitle())
       .description(productdto.getDescription())
       .image(productdto.getImage())
       .price(productdto.getPrice())
       .build();
       
     return productrepo.save(newproduct);
    }





}
