package com.shopsphere.service;

import com.shopsphere.repository.ProductRepository;
import com.shopsphere.entity.Order;
import com.shopsphere.entity.OrderItem;
import com.shopsphere.entity.Product;
import com.shopsphere.exception.InsufficientStockException;
import com.shopsphere.exception.OrderNotFoundException;
import com.shopsphere.exception.ProductNotFoundException;
import com.shopsphere.repository.OrderRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service 
public class OrderService {
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public OrderService(ProductRepository productRepository, OrderRepository orderRepository){
        
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional 
    public Order placeOrder(Map<Long, Integer> cart){
        if(cart == null || cart.isEmpty()){
            throw new IllegalArgumentException("Cart Cannot be null or empty");
        }

        List<OrderItem> orderItems = new ArrayList<>();

        for(Map.Entry<Long, Integer> entry : cart.entrySet()){
            Long productId = entry.getKey();
            Integer quantity = entry.getValue();

            if(productId == null || productId <= 0){
                throw new IllegalArgumentException("Invalid Product ID.");
            }

            if(quantity == null || quantity <= 0){
                throw new IllegalArgumentException("Quantity Must be Greater Than Zero.");
            }

            Product product = productRepository.findById(productId)
                        .orElseThrow(() -> new ProductNotFoundException(
                            "Product Not Found with ID: " + productId
                        )
                    );

            if(product.getStockQuantity() < quantity){
                throw new InsufficientStockException("Insufficient Stock for Product: " + product.getName());
            }

            OrderItem item = new OrderItem(product, quantity, product.getPrice());

            orderItems.add(item);
        }

        for(OrderItem item : orderItems){
            Product product = item.getProduct();

            product.decreaseStock(item.getQuantity());
        }

        Order order = new Order(orderItems);

        return orderRepository.save(order);
    }

    public Order getOrderById(Long id){
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(
                    "Order Not Found with ID: " + id
                )
            );
    }

    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }
}
