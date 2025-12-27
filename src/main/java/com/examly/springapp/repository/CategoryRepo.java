package com.examly.springapp.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
@Repository
public interface CategoryRepo extends JpaRepository<Category,Long> {

   
    
}
