package com.revision.product.service;

import com.revision.product.dto.CategoryDTO;
import com.revision.product.entity.Category;
import com.revision.product.mapper.CategoryMapper;
import com.revision.product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.hibernate.dialect.function.array.ArrayContainsUnnestFunction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    // create category
    public CategoryDTO createCategory(CategoryDTO categoryDTO){
        Category category=CategoryMapper.toCategoryEntity(categoryDTO);
        category=categoryRepository.save(category);
        return CategoryMapper.toCategoryDTO(category);
    }

    // get all categories
    public List<CategoryDTO>getAllCategories(){
        return categoryRepository.findAll().stream().map(CategoryMapper::toCategoryDTO).toList();
    }
    // get category by id
    public CategoryDTO getCategoryById(Long id){
        //that categoryRepository.findByID will give the value in Category then we use mapper to change it
         Category category=categoryRepository.findById(id).orElseThrow
                 (()-> new RuntimeException("Category is not present..."));
         return CategoryMapper.toCategoryDTO(category);
    }
    // delete category
    public String deleteCategory(Long id){
        categoryRepository.deleteById(id);
        return "Category has been deleted...";
    }
    // update category
    public CategoryDTO updateCategory(Long id,CategoryDTO categoryDTO){
        Category category=categoryRepository.findById(id).orElseThrow(()-> new RuntimeException("Category not found..."));
        category.setName(categoryDTO.getName());
        return CategoryMapper.toCategoryDTO(category);
    }
}
