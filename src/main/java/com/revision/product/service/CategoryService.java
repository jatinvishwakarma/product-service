package com.revision.product.service;

import com.revision.product.dto.CategoryDTO;
import com.revision.product.entity.Category;
import com.revision.product.mapper.CategoryMapper;
import com.revision.product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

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
    // get category by id
    // delete category
}
