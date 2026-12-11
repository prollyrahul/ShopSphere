package com.shopsphere.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateProductRequest {
    
    @NotBlank(message = "Product name cannot be blank.")
    private String name;

    @NotNull(message = "Stock quantity is required.")
    @PositiveOrZero(message = "Stock quantity cannot be negative")
    private Integer stockQuantity;

    @NotNull(message = "Product price is required.")
    @Positive(message = "Product price must be greater than zero")
    private BigDecimal price;

    @JsonCreator
    public CreateProductRequest(
        @JsonProperty("name") String name,
        @JsonProperty("stockQuantity") Integer stockQuantity,
        @JsonProperty("price") BigDecimal price
    ){
        this.name = name;
        this.stockQuantity = stockQuantity;
        this.price = price;
    }
    
    public String getName(){
        return name;
    }

    public Integer getStockQuantity(){
        return stockQuantity;
    }

    public BigDecimal getPrice(){
        return price ; 
    }
}
