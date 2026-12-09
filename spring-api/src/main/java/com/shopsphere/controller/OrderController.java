package com.shopsphere.controller;

import com.shopsphere.entity.Order;
import com.shopsphere.service.OrderService;

import java.util.List;
import java.util.Map;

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
    public Order placOrder(@RequestBody Map<Long, Integer> cart){
        return orderService.placeOrder(cart);
    }

    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id){
        return orderService.getOrderById(id);
    }
}
