package com.examly.springapp.service;
import com.examly.springapp.repository.CategoryRepo;
import com.examly.springapp.model.Category;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import org.springframework.stereotype.Service;
@Service
public class CategoryService {
    private CategoryRepo categoryRepo;
    public CategoryService(CategoryRepo categoryRepo){
        this.categoryRepo=categoryRepo;
    }
    public Category addCategory(Category category){
        return categoryRepo.save(category);
    }
    public List<Category>getAllCategories(){
        return categoryRepo.findAll();
    }
    public Category getCategoryById(Long id){
        return categoryRepo.findById(id).orElse(null);
    }
    public Page<Category>getcategoriesWithPagination(Integer page,Integer size){
        return categoryRepo.findAll(PageRequest.of(page,size));
    }
    public Category updateCategory(Long id, Category category) {
    Category existing = categoryRepo.findById(id).orElse(null);
    if (existing == null) {
        return null;
    }
    existing.setCategoryName(category.getCategoryName());
    return categoryRepo.save(existing);
}

    
}
