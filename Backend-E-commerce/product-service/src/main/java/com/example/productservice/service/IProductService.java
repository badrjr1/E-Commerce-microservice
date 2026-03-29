package com.example.productservice.service;

import com.example.productservice.dto.ProductDto;
import com.example.productservice.model.Product;

import java.util.List;

public interface IProductService {
    List<ProductDto> getAllproduct();
    ProductDto getProductById(Long id);
    void saveProduct(ProductDto product);

    void deleteProduct(Long id);
    int getStock(Long id);
    void setstock(Long id , Integer stock);
}
