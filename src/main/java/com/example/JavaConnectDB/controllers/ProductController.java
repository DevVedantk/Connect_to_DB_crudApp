package com.example.JavaConnectDB.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.JavaConnectDB.dtos.ProductDTO;
import com.example.JavaConnectDB.dtos.ProductResponseDTO;
import com.example.JavaConnectDB.schema.Product;
import com.example.JavaConnectDB.service.ProductService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController

@RequestMapping("/api/v1/products")
public class ProductController {
   
   private final ProductService productservice;


    @GetMapping
    public  List<ProductResponseDTO> getAllProducts(){
        return productservice.getAllProducts();
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProduct(@PathVariable Long id){
       productservice.deleteProduct(id);
    }

    @PostMapping("/create")
    public Product createProduct(@RequestBody ProductDTO productdto){
        return productservice.createProduct(productdto);
    }

    // api/v1/search?Category=electronics
    // @GetMapping("/search")
    // public List<Product> searchProduct(@RequestParam("Category") String category){

    //     // return productservice.
    // }


    
}
