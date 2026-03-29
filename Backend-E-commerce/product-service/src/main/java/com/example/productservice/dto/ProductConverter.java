package com.example.productservice.dto;

import com.example.productservice.model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductConverter {

    public static ProductDto toDto(Product product) {
        if (product == null || product.getId() == null)
            return null;
        ProductDto productDto = new ProductDto();
        productDto.setId(product.getId());
        productDto.setName(product.getName());
        productDto.setDescription(product.getDescription());
        productDto.setPrice(product.getPrice());
        productDto.setStock(product.getStock());
        return productDto;
    }

    public static Product toModel(ProductDto productDto) {
        Product product = new Product();
        if (productDto.getId() != null)
            product.setId(productDto.getId());
        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setStock(productDto.getStock());
        return product;
    }

    public static List<ProductDto> toListDto(List<Product> products) {
        List<ProductDto> listDto = new ArrayList<>();
        for (Product product : products) {
            listDto.add(toDto(product));
        }
        return listDto;
    }
}
