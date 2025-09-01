package com.revision.product.service;

import com.revision.product.dto.ProductDTO;
import com.revision.product.entity.Category;
import com.revision.product.entity.Product;
import com.revision.product.exception.CategoryNotFound;
import com.revision.product.mapper.ProductMapper;
import com.revision.product.repository.CategoryRepository;
import com.revision.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    // So because of the categoryID and verifying in the database if the category is present or not we need this
    @Autowired
    private CategoryRepository categoryRepository;

    //create product
    public ProductDTO createProduct(ProductDTO productDTO){
        /*
        * productDto have name, desc, price, categoryID
        * */
        // we got the categoryID then we'll check first if this id is available in the database or not
        Category category=categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(() -> new CategoryNotFound("Category Not Found..."));

        //then we use mapper to create the product with the productDTO
        Product product= ProductMapper.toProductEntity(productDTO,category);
        //we'll save the product
        product=productRepository.save(product);
        //then we'll return the productDTO
        return ProductMapper.toProductDTO(product);
    }

    //get all products
    public List<ProductDTO>getAllProducts(){
        return productRepository.findAll().stream().map(ProductMapper::toProductDTO).toList();
    }

    //get productById
    public ProductDTO getProductById(Long id){
        //we get the entity value while using findById in which it's optional value then we use orElseThrow
       Product product= productRepository.findById(id).orElseThrow(()-> new RuntimeException("No Product found..."));
       return ProductMapper.toProductDTO(product);
    }
    //delete product by id
    public String deleteProduct(Long id) {
        productRepository.deleteById(id);
        return "Product has been deleted....";
    }

    //Update Product
    public ProductDTO updateProduct(Long id, ProductDTO productDTO){
        Product product=productRepository.findById(id).orElseThrow(()-> new RuntimeException("Product not available..."));
        Category category=categoryRepository.findById(id).orElseThrow(()-> new RuntimeException("Category not available..."));
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);
        productRepository.save(product);
        return ProductMapper.toProductDTO(product);
    }
}
