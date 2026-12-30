package com.example.JavaConnectDB.service;

import java.util.List;

import com.example.JavaConnectDB.schema.Category;

import org.springframework.stereotype.Service;

import com.example.JavaConnectDB.dtos.CategoryDTO;
import com.example.JavaConnectDB.exceptions.ResourceNotFoundException;
import com.example.JavaConnectDB.repositories.CategoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService {
   
    private final CategoryRepository catrepo;
    

    public List<Category> getallCategory(){
        
        return catrepo.findAll();
    }


    public Category createCategory(CategoryDTO categorydto){
      Category newcategory=Category.builder()
        .name(categorydto.getName())
       .build();
       
     return catrepo.save(newcategory);
    }

    public Category getCategoryById(Long id){
        return catrepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
    }

    public void deleteCategory(Long id){
      Category category=catrepo.findById(id).orElseThrow(()->
    new ResourceNotFoundException("Category with " + id +  " not found"));
    catrepo.delete(category);
    }


}
