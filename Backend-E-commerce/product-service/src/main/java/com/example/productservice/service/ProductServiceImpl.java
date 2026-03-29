package com.example.productservice.service;

import com.example.productservice.dto.ProductConverter;
import com.example.productservice.dto.ProductDto;
import com.example.productservice.model.Product;
import com.example.productservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.boot.CommandLineRunner;

import java.util.List;

@Service
public class ProductServiceImpl implements IProductService , CommandLineRunner{ //
    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<ProductDto> getAllproduct() {
        List<Product> list = productRepository.findAll();
        return ProductConverter.toListDto(list);
    }

    @Override
    public ProductDto getProductById(Long id) {
        Product p = productRepository.getById(id);
        return ProductConverter.toDto(p);
    }

    @Override
    public void saveProduct(ProductDto product) {
        System.out.println(product);
        Product prod = ProductConverter.toModel(product);
        if(product.getId() != null)
            prod.setId(product.getId());
        System.out.println(prod);
        productRepository.save(prod);
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public int getStock(Long id) {
        Product product = productRepository.getById(id);
        return product.getStock();
    }

    @Override
    public void setstock(Long id, Integer stock) {
        Product product = productRepository.getById(id);
        if (product == null) {
            throw new RuntimeException("product not found");
        }
        if (product.getStock() < stock) {
            throw new RuntimeException("stock not enough");
        }
        product.setStock(stock);
        saveProduct(ProductConverter.toDto(product));
    }

    @Override
    public void run(String... args) throws Exception {
        productRepository.deleteAll();
        productRepository.save(new Product("iPhone 15", "Smartphone Apple dernière génération", 1199.00, 50));
        productRepository.save(new Product("MacBook Air M3", "Ultraportable performant et silencieux", 1499.00, 30));
        productRepository.save(new Product("AirPods Pro 2", "Écouteurs sans fil avec réduction de bruit", 299.00, 120));
        productRepository.save(new Product("Samsung Galaxy S24", "Smartphone Android haut de gamme", 999.00, 40));
        productRepository.save(new Product("Sony WH-1000XM5", "Casque Bluetooth avec ANC premium", 399.00, 80));
        productRepository.save(new Product("Nintendo Switch OLED", "Console portable avec écran OLED amélioré", 349.00, 25));

    }
}

