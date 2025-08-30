package com.revision.product.mapper;

import com.revision.product.dto.CategoryDTO;
import com.revision.product.entity.Category;
import com.revision.product.entity.Product;

import java.util.List;


public class CategoryMapper {
    public static Category toCategoryEntity(CategoryDTO categoryDTO){
        Category category=new Category();
        category.setName(categoryDTO.getName());
        return category;
    }
    public static CategoryDTO toCategoryDTO(Category category){
        if(category==null)return null;
        CategoryDTO categoryDTO=new CategoryDTO();
        categoryDTO.setId(category.getId());
        categoryDTO.setName(category.getName());
        List<Product> items = category.getProducts();
        if (items == null || items.isEmpty()) {
            categoryDTO.setProducts(java.util.Collections.emptyList());
        } else {
            // If you're on Java 11, use Collectors.toList(); on 17, .toList() is fine
            categoryDTO.setProducts(items.stream()
                    .filter(java.util.Objects::nonNull)
                    .map(ProductMapper::toProductDTO)
                    .toList());
        }
        return categoryDTO;
    }
}
