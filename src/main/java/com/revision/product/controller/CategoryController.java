package com.revision.product.controller;

import com.revision.product.dto.CategoryDTO;
import com.revision.product.exception.CategoryAlreadyExist;
import com.revision.product.mapper.CategoryMapper;
import com.revision.product.service.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@AllArgsConstructor
public class CategoryController {
    @Autowired
    private CategoryService categoryService;
    //get categories
    @GetMapping
    public List<CategoryDTO>getAllCategories(){
        return categoryService.getAllCategories();
    }
    //create categories
    @PostMapping
    public ResponseEntity<?> createCategory(@RequestBody CategoryDTO categoryDTO){
        //we don't need to use try catch block because we are using global exception handler
//        try{
//            CategoryDTO savedDTO=categoryService.createCategory(categoryDTO);
//            return ResponseEntity.status(HttpStatus.CREATED).body(savedDTO);
//        }catch (CategoryAlreadyExist ex) {
//            return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
//        }
        CategoryDTO savedDTO=categoryService.createCategory(categoryDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDTO);

    }
    //get categoryById
    @GetMapping("/{id}")
    public CategoryDTO getCategoryById(@PathVariable Long id){
        return categoryService.getCategoryById(id);
    }
    //delete category
    @DeleteMapping("{id}")
    public String deleteCategory(@PathVariable Long id){
        return categoryService.deleteCategory(id);
    }
    // update category
    @PutMapping("{id}")
    public CategoryDTO updateCategory(@PathVariable Long id,@RequestBody CategoryDTO categoryDTO){
        return categoryService.updateCategory(id,categoryDTO);
    }
}
