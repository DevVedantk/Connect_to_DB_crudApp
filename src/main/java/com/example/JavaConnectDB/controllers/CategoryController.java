package com.example.JavaConnectDB.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.JavaConnectDB.dtos.CategoryDTO;
import com.example.JavaConnectDB.schema.Category;
import com.example.JavaConnectDB.service.CategoryService;
import com.example.JavaConnectDB.utils.ApiResponse;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController

@RequestMapping("/api/v1/category")
public class CategoryController {

   private final CategoryService catservice;
     
    @GetMapping
    public ResponseEntity<ApiResponse<List<Category>>> getallCategory(){
        List<Category> categories=catservice.getallCategory();

        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(categories, "Categories fetch successfully"));

    }

     @PostMapping("/create")
    public ResponseEntity<ApiResponse<Category>> createProduct(@RequestBody CategoryDTO categorydto){
        Category category=catservice.createCategory(categorydto);
        return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(ApiResponse.success(category, "Category created successfully!!"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCategory(@PathVariable Long id){
      catservice.deleteCategory(id);
      return ResponseEntity.ok(ApiResponse.success(null, "category deleted!!"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Category>> getCategoryById(@PathVariable Long id){
        Category category=catservice.getCategoryById(id);
        return ResponseEntity.ok(ApiResponse.success(category, "category fetched"));

    }



}

