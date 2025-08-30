package com.revision.product.dto;

import com.revision.product.entity.Product;

public class ProductDTO {
    private Long id;

    public Long getId() {
        return id;
    }

    public ProductDTO(Long id, String name, String desc, Double price, Long categoryId) {
        this.id = id;
        this.name = name;
        this.desc = desc;
        this.price = price;
        this.categoryId = categoryId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
    public ProductDTO(){

    }

    private String name;
    private String desc;
    private Double price;
    private Long categoryId;
}
