package com.revision.product.service;

import com.revision.product.dto.CategoryDTO;
import com.revision.product.entity.Category;
import com.revision.product.exception.CategoryAlreadyExist;
import com.revision.product.mapper.CategoryMapper;
import com.revision.product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.hibernate.dialect.function.array.ArrayContainsUnnestFunction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    // create category
    public CategoryDTO createCategory(CategoryDTO categoryDTO){
        //we are learning global exception
        //now as we know it can create duplicate category, so we'll overcome with that via checking
        Optional<Category> optionalCategory=categoryRepository.findByName(categoryDTO.getName());
        if(optionalCategory.isPresent())throw new CategoryAlreadyExist("Category is already present...");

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
