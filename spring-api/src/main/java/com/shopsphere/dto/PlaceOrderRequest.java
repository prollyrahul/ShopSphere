package com.shopsphere.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Collections;

public class PlaceOrderRequest {
    
    @NotEmpty(message = "Order must contain at least one product")
    private Map<
        @NotNull @Positive Long, 
        @NotNull @Positive Integer> cart;

    @JsonCreator
    public PlaceOrderRequest(@JsonProperty("cart") Map<Long, Integer> cart){
        this.cart = cart;
    }

    public Map<Long, Integer> getCart(){
        return Collections.unmodifiableMap(cart); 
    }
}
