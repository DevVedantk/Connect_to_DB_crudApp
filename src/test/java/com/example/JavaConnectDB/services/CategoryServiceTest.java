package com.example.JavaConnectDB.services;



import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.JavaConnectDB.dtos.CategoryDTO;
import com.example.JavaConnectDB.exceptions.ResourceNotFoundException;
import com.example.JavaConnectDB.repositories.CategoryRepository;
import com.example.JavaConnectDB.schema.Category;
import com.example.JavaConnectDB.service.CategoryService;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {

    // we have to create mock for categoryRepository using mockito
    @Mock
    private CategoryRepository catrepo;

    @InjectMocks
    private CategoryService categoryService; // this is real service not mock
   
    @Test
    void createCategory_saveAndReturnCategory(){
        CategoryDTO dto=CategoryDTO.builder().name("test category").build();
        Category testCategory=Category.builder().name("test category").build();
        testCategory.setId(1L);

        when(catrepo.save(any(Category.class))).thenReturn(testCategory);

        Category result=categoryService.createCategory(dto);

        assertEquals("test category", result.getName());
        assertEquals(1L, result.getId());

    }

    @Test
    void getCategoryById_whenFoundReturnCategory(){
       Category testCategory=Category.builder().name("test category").build();
       testCategory.setId(1L);
       when(catrepo.findById(1L)).thenReturn(Optional.of(testCategory));

       Category result=categoryService.getCategoryById(1L);
         assertEquals(1L, result.getId());

    }

    @Test
    void getCategoryById_whenNotFound_throwResourceNotFoundException(){
        when(catrepo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, ()-> categoryService.getCategoryById(1L));
    }

}
