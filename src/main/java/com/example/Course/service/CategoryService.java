/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.service;

/**
 *
 * @author leva_
 */
import com.example.Course.dto.CategoryDto;
import com.example.Course.model.Category;
import com.example.Course.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category addCategory(CategoryDto dto) {
    if (categoryRepository.findByName(dto.getName()).isPresent()) {
        throw new RuntimeException("Категория с таким названием уже существует");
    }
    Category category = new Category();
    category.setName(dto.getName());
    category.setDescription(dto.getDescription());
    return categoryRepository.save(category);
}

    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Категория не найдена"));
    }

    public void deleteCategory(Long id) {
    Category category = getCategoryById(id);
    
    if (!category.getProducts().isEmpty()) {
        throw new RuntimeException("Невозможно удалить категорию, так как в ней есть продукты");
    }
    
    categoryRepository.deleteById(id);
}
    
    
    public void updateCategory(CategoryDto dto) {
    Category existing = getCategoryById(dto.getId());
    if (!existing.getName().equals(dto.getName()) && 
        categoryRepository.findByName(dto.getName()).isPresent()) {
        throw new RuntimeException("Категория с таким названием уже существует");
    }
    existing.setName(dto.getName());
    existing.setDescription(dto.getDescription());
    categoryRepository.save(existing);
}
    
    
}