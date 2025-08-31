package com.revision.product.mapper;

import com.revision.product.dto.ProductDTO;
import com.revision.product.entity.Category;
import com.revision.product.entity.Product;

public class ProductMapper {
    // toproductDTO
    public static ProductDTO toProductDTO(Product product){
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory().getId()
        );
    }
    // toProduct
    public static Product toProductEntity(ProductDTO productDTO, Category category){
        Product product=new Product();
        //product.setId(productDTO.getId());It'll automatically create
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);
        return product;
    }
}
