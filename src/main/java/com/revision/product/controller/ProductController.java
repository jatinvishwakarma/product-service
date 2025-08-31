package com.revision.product.controller;

import com.revision.product.dto.ProductDTO;
import com.revision.product.mapper.ProductMapper;
import com.revision.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    //getProducts
    @GetMapping
    public List<ProductDTO>getAllProducts(){
        return productService.getAllProducts();
    }
    //create product
    @PostMapping
    public ProductDTO createProduct(@RequestBody ProductDTO productDTO){
        return productService.createCatagory(productDTO);
    }
    //update product
    @PutMapping("{id}")
    public ProductDTO updateProduct(@PathVariable Long id,@RequestBody ProductDTO productDTO){
        return productService.updateProduct(id,productDTO);
    }
    // get product by id...
    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable Long id){
       return productService.getProductById(id);
    }
    //delete product
    @DeleteMapping("{id}")
    public String deleteProduct(@PathVariable Long id){
        return productService.deleteProduct(id);
    }
}
