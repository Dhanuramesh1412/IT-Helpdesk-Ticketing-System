package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryService {
    
    @Autowired
    private CategoryRepo categoryRepo;
    
    public Category saveCategory(Category category) {
        return categoryRepo.save(category);
    }
    
    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }
    
    public Optional<Category> getCategoryById(Long id) {
        return categoryRepo.findById(id);
    }
}