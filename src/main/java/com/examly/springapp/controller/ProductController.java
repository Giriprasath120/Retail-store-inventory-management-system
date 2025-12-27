package com.examly.springapp.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
@RestController
@RequestMapping("/api/products")
public class ProductController{
  private ProductService productService;
  public ProductController(ProductService productService){
    this.productService=productService;


  }
  @GetMapping
  public ResponseEntity<List<Product>>getAllProducts(){
      List<Product> products=productService.getAllProducts();
      if(products==null||products.isEmpty()){
          return ResponseEntity.noContent().build();
      }
      return ResponseEntity.ok(products);
  }
  @PostMapping
  public ResponseEntity<Product> createProduct(
          @RequestBody(required = false) Product product) {

      if (product == null) {
          return ResponseEntity.badRequest().build(); // 400
      }

      Product savedProduct = productService.addProduct(product);
      return new ResponseEntity<>(savedProduct, HttpStatus.CREATED); // 201
  }
  @GetMapping("/{id}")
  public ResponseEntity<Product> getProductById(@PathVariable Long id) {
      Product product = productService.getProductById(id);
      if (product == null) {
          return ResponseEntity.notFound().build();
      }
      return ResponseEntity.ok(product);
  }
     @PutMapping("/{id}")
public ResponseEntity<Product> updateProduct( @PathVariable("id") Long productId, @RequestBody Product product) {
            Product updatedProduct=productService.updateProductById(productId, product);
            if(updatedProduct==null){
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(updatedProduct);


}
@GetMapping("/category/{categoryName}")
public ResponseEntity<?> getProductsByCategoryName(
        @PathVariable String categoryName) {

    List<Product> products =
            productService.getProductsByCategoryName(categoryName);

    if (products == null || products.isEmpty()) {
        return ResponseEntity.noContent().build();
    }

    return ResponseEntity.ok(products);
}
@GetMapping("/name/{productName}")
public ResponseEntity<?> getProductsByName(
        @PathVariable String productName) {

    List<Product> products =
            productService.getProductsByName(productName);

    if (products == null || products.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND) .body("No products found with name: " + productName);
    }

    return ResponseEntity.ok(products);
}


}