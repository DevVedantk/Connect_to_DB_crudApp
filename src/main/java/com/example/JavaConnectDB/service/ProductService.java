package com.example.JavaConnectDB.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.JavaConnectDB.dtos.ProductDTO;
import com.example.JavaConnectDB.dtos.ProductResponseDTO;
import com.example.JavaConnectDB.exceptions.ResourceNotFoundException;
import com.example.JavaConnectDB.repositories.ProductRepository;
import com.example.JavaConnectDB.schema.Category;
import com.example.JavaConnectDB.schema.Product;
import com.example.JavaConnectDB.service.cache.ProductRedisCache;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor


public class ProductService {
         
    
   private final ProductRepository productrepo;
   private final CategoryService catservice;
   private final ProductRedisCache productRedisCache;

    public List<ProductResponseDTO> getAllProducts(){
       List<Product> list=productrepo.findAll();

       List<ProductResponseDTO>prodresponse=new ArrayList<>();

       for(Product product:list){
         ProductResponseDTO responseData=ProductResponseDTO.builder().
         id(product.getId())
         .title(product.getTitle())
         .price(product.getPrice())
         .description(product.getDescription())
         .image(product.getImage())
         .build();
         prodresponse.add(responseData);
       }

       return prodresponse;
    }

    public void deleteProduct(Long id){
      Product product=productrepo.findById(id)
       .orElseThrow(() -> new ResourceNotFoundException("product not found"));
         productrepo.delete(product);
    }

    public ProductResponseDTO getProductById(Long id){
        
      

       Optional<ProductResponseDTO>productResponseCache=productRedisCache.getProduct(id);
       if(productResponseCache.isPresent()){
        return productResponseCache.get();
       }
       else{

        Product product=productrepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("product not found"));
         ProductResponseDTO responseData=ProductResponseDTO.builder().
         id(product.getId())
         .title(product.getTitle())
         .price(product.getPrice())
         .description(product.getDescription())
         .image(product.getImage())
         .build();

         productRedisCache.putProduct(id, responseData);
         
         return responseData;
       }
    }

    public Product createProduct(ProductDTO productdto){
      Category category=catservice.getCategoryById(productdto.getCategory_id());

      Product newproduct=Product.builder()
       .title(productdto.getTitle())
       .description(productdto.getDescription())
       .category(category)
       .image(productdto.getImage())
       .price(productdto.getPrice())
       .build();
       
     return productrepo.save(newproduct);
    }





}
