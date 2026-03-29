package com.example.orderservice.controller;

import com.example.orderservice.dto.OrderDto;

import com.example.orderservice.model.OrderStatus;
import com.example.orderservice.service.IOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private IOrderService service;

    @GetMapping(value = "")
    public List<OrderDto> getOrders() {
        return service.getAllOrders();
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Object> getProduct(@PathVariable(value = "id") Long id) {
        OrderDto productfound = service.getOrderById(id);
        if (productfound == null) {
            return new ResponseEntity<>("order doesn't exist", HttpStatus.OK);
        }
        return new ResponseEntity<>(productfound, HttpStatus.OK);
    }

    //    ClientDto client, List<Long> productIds
    @PostMapping(value = "")
    public ResponseEntity<Object> createorder(@RequestBody OrderDto order) {
        service.createOrder(order.getClient(), order.getItems());
        return new ResponseEntity<>("order is created successfully",
                HttpStatus.CREATED);
    }

    @PutMapping(value = "/upstatus/{id}")
    public ResponseEntity<Object> updateStatus(@PathVariable(value = "id") Long id, @RequestBody OrderStatus status) {
        service.updateStatus(id, status);
        return new ResponseEntity<>("orders status is updated successsfully",
                HttpStatus.OK);
    }

    @DeleteMapping(value = "")
    public ResponseEntity<Object> deleteOrder(@PathVariable(value = "id") Long id) {
        OrderDto order = service.getOrderById(id);
        if (order == null) {
            return new ResponseEntity<>("order doesn't exist", HttpStatus.OK);
        }
        service.deleteOrderById(id);
        return new ResponseEntity<>("order is deleted successfully", HttpStatus.OK);
    }
}
