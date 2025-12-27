package com.examly.springapp.controller;
import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.service.CategoryService;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import java.util.List;
import com.examly.springapp.model.Category;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.http.HttpStatus;
@RestController
@RequestMapping("/api/categories")
public class CategoryController{
    private CategoryService categoryService;
    
    public CategoryController(CategoryService categoryService){
        this.categoryService=categoryService;
    }
    @GetMapping
    public ResponseEntity<List<Category>>getAllCategories(){
        List<Category> categories=categoryService.getAllCategories();
        if(categories==null||categories.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }
    @PostMapping
    public ResponseEntity<Category> createCategory(
            @RequestBody(required = false) Category category) {

        if (category == null) {
            return ResponseEntity.badRequest().build(); // 400
        }

        Category savedCategory = categoryService.addCategory(category);
        return new ResponseEntity<>(savedCategory, HttpStatus.CREATED); // 201
    }
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
        Category category = categoryService.getCategoryById(id);
        if (category == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(category);
    }
    @GetMapping("page/{page}/{size}")
    public ResponseEntity<Page<Category>>getcategoriesWithPagination(@PathVariable Integer page,@PathVariable Integer size){
        return ResponseEntity.ok(categoryService.getcategoriesWithPagination(page,size));
    }
 

// DELETE /api/categories/{id}
@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {

    // Dummy implementation for Day 6
    return ResponseEntity.noContent().build();
}
 @PutMapping("/{id}")
public ResponseEntity<Category> updateCategory(
        @PathVariable Long id,
        @RequestBody Category category) {

    Category updated = categoryService.updateCategory(id, category);
    if (updated == null) {
        return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(updated);
}


    
}