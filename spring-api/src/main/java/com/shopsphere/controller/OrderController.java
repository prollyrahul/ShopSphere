package com.shopsphere.controller;

import com.shopsphere.dto.PlaceOrderRequest;
import com.shopsphere.entity.Order;
import com.shopsphere.service.OrderService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController 
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    
    public OrderController(OrderService orderService){
        this.orderService = orderService; 
    }

    @GetMapping 
    public List<Order> getAllOrders(){
        return orderService.getAllOrders();
    }

    @PostMapping 
    public Order placOrder(@Valid @RequestBody PlaceOrderRequest request){
        return orderService.placeOrder(request.getCart());
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id){
        return orderService.getOrderById(id);
    }
}
