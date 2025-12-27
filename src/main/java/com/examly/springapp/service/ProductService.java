package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;
@Service
public class ProductService {
    private ProductRepo productRepo;
    public ProductService(ProductRepo productRepo){
        this.productRepo=productRepo;
    }
     public Product addProduct(Product product){
        return productRepo.save(product);
    }
    public List<Product>getAllProducts(){
        return productRepo.findAll();
    }
    public Product getProductById(Long productId){
        return productRepo.findById(productId).orElse(null);
    }
    public Product updateProductById(Long productId,Product updatedProduct){
        Product existingProduct=productRepo.findById(productId).orElse(null);
        if(existingProduct== null){
            return null;
        }
        existingProduct.setProductName(updatedProduct.getProductName());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setStockQuantity(updatedProduct.getStockQuantity());
        existingProduct.setCategory(updatedProduct.getCategory());


        return productRepo.save(existingProduct);
    
    
    
    }
    public List<Product> getProductsByCategoryName(String categoryName) {
    return productRepo.findProductsByCategoryName(categoryName);
}

public List<Product> getProductsByName(String productName) {
    return productRepo.findProductsByName(productName);
}



  
}
