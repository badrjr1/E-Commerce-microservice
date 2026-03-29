package com.example.productservice.controller;


import com.example.productservice.dto.ProductDto;
import com.example.productservice.service.IProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private IProductService service;

    @GetMapping(value = "")
    public List<ProductDto> getAllProducts() {
        return service.getAllproduct();
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Object> getProduct(@PathVariable(value = "id") Long id) {
        ProductDto productfound = service.getProductById(id);
        if (productfound == null) {
            return new ResponseEntity<>("product doesn't exist", HttpStatus.OK);
        }
        return new ResponseEntity<>(productfound, HttpStatus.OK);
    }

    @PostMapping(value = "")
    public ResponseEntity<Object> createproduct(@Valid @RequestBody ProductDto product) {
        service.saveProduct(product);
        return new ResponseEntity<>("product is created successfully",
                HttpStatus.CREATED);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Object> updateProduct(@PathVariable(value = "id") Long id, @RequestBody ProductDto product) {
        try {
            ProductDto productfound = service.getProductById(id);
//            if (productfound == null)
//                return new ResponseEntity<>("product doesn't exist", HttpStatus.OK);
            productfound.setId(id);
            productfound.setName(product.getName());
            productfound.setDescription(product.getDescription());
            productfound.setPrice(product.getPrice());
            productfound.setStock(product.getStock());
            service.saveProduct(productfound);
            return new ResponseEntity<>("product is updated successsfully",
                    HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }

    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Object> deleteProduct(@PathVariable(value = "id") Long id) {
        ProductDto productfound = service.getProductById(id);
        if (productfound == null)
            return new ResponseEntity<>("product doesn't exist", HttpStatus.OK);
        service.deleteProduct(id);
        return new ResponseEntity<>("product is deleted successsfully",
                HttpStatus.OK);
    }


    @PutMapping(value = "/setstock/{id}")
    public ResponseEntity<Object> setstock(@PathVariable(value = "id") Long id, @RequestBody Integer stock) {
        ProductDto productfound = service.getProductById(id);
        if (productfound == null)
            return new ResponseEntity<>("product doesn't exist", HttpStatus.OK);
        service.setstock(id, stock);
        return new ResponseEntity<>("product stock is updated successsfully",
                HttpStatus.OK);
    }
}
