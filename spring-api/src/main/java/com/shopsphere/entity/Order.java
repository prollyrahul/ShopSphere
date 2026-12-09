package com.shopsphere.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity 
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @JsonManagedReference
    @OneToMany(mappedBy = "order",
        cascade = CascadeType.ALL
    )
    private List<OrderItem> items = new ArrayList<>();

    protected Order(){
        // For JPA 
    }

    public Order(List<OrderItem> items){

        if(items == null || items.isEmpty()){
            throw new IllegalArgumentException("An Order Must Contain At Least One Item.");
        }

        for(OrderItem item : items){
            if(item == null){
                throw new IllegalArgumentException("Order Item Cannot Contain Null");
            }
        }

        this.items = new ArrayList<>(items); 
        this.status = OrderStatus.PENDING;

        for(OrderItem item : items){
            item.setOrder(this);
        }
    }
    
    public void setStatus(OrderStatus status){

        if(status == null){
            throw new IllegalArgumentException("Order Status Cannot be Null");
        }
        this.status = status;
    }
    
    public Long getId(){
        return id;
    }

    public OrderStatus getStatus(){
        return status;
    }

    public List<OrderItem> getItems(){
        return Collections.unmodifiableList(items);
    }
 
}
