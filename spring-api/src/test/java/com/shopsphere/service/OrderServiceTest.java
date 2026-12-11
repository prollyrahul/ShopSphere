package com.shopsphere.service;

import com.shopsphere.entity.Product;
import com.shopsphere.entity.Order;
import com.shopsphere.repository.ProductRepository;
import com.shopsphere.repository.OrderRepository;
import com.shopsphere.exception.InsufficientStockException;
import com.shopsphere.exception.ProductNotFoundException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;
import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock 
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService; 

    @Test
    void placeOrder_shouldCreateOrderSuccessfully(){
        Product product = new Product(
                    "Keyboard", 
                    10, 
                    new BigDecimal("1200.00")
                );

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));
        
        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Order order = orderService.placeOrder(Map.of(1L, 2));

        assertNotNull(order);
        assertEquals(1, order.getItems().size());
        assertEquals(2, order.getItems().get(0).getQuantity());
        assertEquals(new BigDecimal("1200.00"), order.getItems().get(0).getPriceAtPurchase());

        verify(orderRepository).save(any(Order.class));

    }

    @Test
    void placeOrder_shouldRejectInsifficientStock(){
        
        Product product =   new Product(
                    "Keyboard", 
                    1,
                    new BigDecimal("1200.00")
                );

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));
        
        assertThrows(
            InsufficientStockException.class,
            ()-> orderService.placeOrder(Map.of(1L, 2))
        );

        assertEquals(1, product.getStockQuantity());
        verify(orderRepository, never()).save(any(Order.class));
    }

    @Test
    void placeOrder_shouldRejectMissingProduct(){

        when(productRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
            ProductNotFoundException.class, 
            () -> orderService.placeOrder(Map.of(99L, 1))
        );

        verify(orderRepository, never()).save(any(Order.class));
    }

    @Test
    void placeOrder_shouldReduceProductStock(){

        Product product = new Product(
                    "Keyboard",
                    10,
                    new BigDecimal("1200.00")
                );
        
        when(productRepository.findById(1L))
                    .thenReturn(Optional.of(product));
        
        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        orderService.placeOrder(Map.of(1L, 3));

        assertEquals(7, product.getStockQuantity());
    }
    
}
