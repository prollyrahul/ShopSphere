package com.shopsphere.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonBackReference; 


@Entity 
@Table(name = "order_items")
public class OrderItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;

    private BigDecimal priceAtPurchase;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order; 

    protected OrderItem(){
        // For JPA
    }

    public OrderItem(Product product, int quantity, BigDecimal priceAtPurchase){

        validateProduct(product);
        validateQuantity(quantity);
        validatePrice(priceAtPurchase);

         this.product = product;
         this.quantity = quantity;
         this.priceAtPurchase = priceAtPurchase;
    }

    public void setOrder(Order order){
        this.order = order;
    }

    public Long getId(){
        return id;
    }

    public int getQuantity(){
        return quantity;
    }

    public BigDecimal getPriceAtPurchase(){
        return priceAtPurchase;
    }

    public Product getProduct(){
        return product;
    }

    public Order getOrder(){
        return order;
    }

    private void validateProduct(Product product){
        if(product == null){
            throw new IllegalArgumentException("Product cannot be null.");
        }
    }

    private void validateQuantity(int quantity){
        if(quantity <= 0){
            throw new IllegalArgumentException("Quantity Must be Greater than zero");
        }
    }

    private void validatePrice(BigDecimal price){
        if(price == null || price.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Purchase Price Must be Greater Than Zero");
        }
    }
}
