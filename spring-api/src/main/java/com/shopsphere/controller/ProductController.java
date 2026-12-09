package com.shopsphere.controller;

import com.shopsphere.entity.Product;
import com.shopsphere.service.ProductService;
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
    public Product createProduct(@RequestBody Product product){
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
}
