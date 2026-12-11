package com.shopsphere.controller;

import com.shopsphere.dto.CreateProductRequest;
import com.shopsphere.entity.Product;
import com.shopsphere.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController 
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }
    
    @PostMapping 
    public Product createProduct(@Valid @RequestBody CreateProductRequest request){
        Product product = new Product(
            request.getName(),
            request.getStockQuantity(),
            request.getPrice()
        );

        return productService.createProduct(product);
    }

    @GetMapping 
    public List<Product> getAllProduct(){
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    @GetMapping("/low-stock")
    public List<Product> getLowStockProducts(
        @RequestParam(defaultValue = "5") int threshold){
            return productService.getLowStockProducts(threshold);
        }

    @GetMapping("/{id}/stock")
    public int getProductStock(@PathVariable Long id){
        return productService.getProductById(id).getStockQuantity();
    }
}
