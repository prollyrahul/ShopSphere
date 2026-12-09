package com.shopsphere.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int stockQuantity;
    private BigDecimal price;

    protected Product() {
        // Default constructor for JPA
    }

    public Product(String name, int stockQuantity, BigDecimal price){

        validateName(name);
        validateStockQuantity(stockQuantity);
        validatePrice(price);
        
        this.name = name;
        this.stockQuantity = stockQuantity;
        this.price = price;
    }

    public void setName(String name){
        validateName(name);
        this.name = name;
    }

    public void setPrice(BigDecimal price){
        validatePrice(price);
        this.price = price;
    }

    public void increaseStock(int quantity){
        if(quantity <=0){
            throw new IllegalArgumentException("Quantity Must be Greater Than Zero.");
        }

        this.stockQuantity += quantity;
    }

    public void decreaseStock(int quantity){
        if(quantity <=0){
            throw new IllegalArgumentException("Quantity Must be Greater Than Zero.");
        }

        if(quantity > stockQuantity){
            throw new IllegalArgumentException("Insufficient Stock.");
        }

        this.stockQuantity -= quantity;
    }

    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getStockQuantity(){
        return stockQuantity;
    }

    public BigDecimal getPrice(){
        return price;
    }

    private void validateName(String name){
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Product Name Cannot be Blank.");
        }
    }

    private void validateStockQuantity(int stockQuantity){
        if(stockQuantity < 0){
            throw new IllegalArgumentException("Stock quantity cannot be negative.");
        }
    }

    private void validatePrice(BigDecimal price){
        if(price == null || price.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Price must be greater than zero.");
        }
    }
}
