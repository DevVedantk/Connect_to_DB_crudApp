package com.example.JavaConnectDB.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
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
import com.example.JavaConnectDB.utils.ApiResponse;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController

@RequestMapping("/api/v1/products")
public class ProductController {
   
   private final ProductService productservice;


    @GetMapping
    public  ResponseEntity<ApiResponse<List<ProductResponseDTO>>> getAllProducts(){
        List<ProductResponseDTO>products=productservice.getAllProducts();

        return ResponseEntity.ok(ApiResponse.success(products, "products fetched successfully!!"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDTO>> getProductById(@PathVariable Long id){
    ProductResponseDTO productResponse=productservice.getProductById(id);

    return ResponseEntity.ok(ApiResponse.success(productResponse, "product fetched successfully!!"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable Long id){
       productservice.deleteProduct(id);
       return ResponseEntity.ok(ApiResponse.success(null, "product deleted!!"));
    }

    @PostMapping("/create")
    public  ResponseEntity<ApiResponse<Product>> createProduct(@RequestBody ProductDTO productdto){
        Product product=productservice.createProduct(productdto);
        return ResponseEntity.ok(ApiResponse.success(product, "Product created!!"));
    }

    // api/v1/search?Category=electronics
    // @GetMapping("/search")
    // public List<Product> searchProduct(@RequestParam("Category") String category){

    //     // return productservice.
    // }


    
}
