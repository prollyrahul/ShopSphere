package com.shopsphere.service;

import com.shopsphere.entity.Product;
import com.shopsphere.repository.ProductRepository;
import com.shopsphere.exception.ProductNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository; 

    public ProductService(ProductRepository productRepository){
       this.productRepository = productRepository; 
    }

    public Product createProduct(Product product){
        return productRepository.save(product);
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public Product getProductById(Long id){
        return productRepository.findById(id)
            .orElseThrow(() -> new ProductNotFoundException(
                "Product not found with ID: " + id
            )
        );
    }

    public List<Product> getLowStockProducts(int threshold){
        if(threshold < 0){
            throw new IllegalArgumentException("Threshold Cannot be Negative.");
        }

        return productRepository.findByStockQuantityLessThan(threshold);
    }
}
