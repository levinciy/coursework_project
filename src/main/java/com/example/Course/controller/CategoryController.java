/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.controller;

/**
 *
 * @author leva_
 */
import com.example.Course.dto.CategoryDto;
import com.example.Course.model.Category;
import com.example.Course.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller

public class CategoryController {

@Autowired
    private CategoryService categoryService;

    @GetMapping("/categories")
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "categories/list";
    }

    @GetMapping("/categories/add")
    public String showAddForm(Model model) {
        model.addAttribute("categoryDto", new CategoryDto());
        return "categories/add";
    }

    @PostMapping("/categories/add")
@PreAuthorize("hasRole('ADMIN')")
public String addCategory(@Valid @ModelAttribute("categoryDto") CategoryDto dto, 
                          BindingResult result) {
    if (result.hasErrors()) {
        return "categories/add"; // Повторный показ формы с ошибками
    }
    categoryService.addCategory(dto);
    return "redirect:/categories";
}

    @PostMapping("/categories/delete/{id}")
@PreAuthorize("hasRole('ADMIN')")
public String deleteCategory(@PathVariable Long id) {
    try {
        categoryService.deleteCategory(id);
    } catch (RuntimeException e) {
        // Логируйте ошибку
        System.out.println("Ошибка удаления категории: " + e.getMessage());
    }
    return "redirect:/categories";
}
    
    @GetMapping("/categories/edit/{id}")
@PreAuthorize("hasRole('ADMIN')")
public String showEditForm(@PathVariable Long id, Model model) {
    Category category = categoryService.getCategoryById(id);
    CategoryDto dto = new CategoryDto();
    dto.setId(category.getId());
    dto.setName(category.getName());
    dto.setDescription(category.getDescription());
    model.addAttribute("categoryDto", dto);
    return "categories/edit";
}

@PostMapping("/categories/update")
@PreAuthorize("hasRole('ADMIN')")
public String updateCategory(@ModelAttribute("categoryDto") CategoryDto dto) {
    categoryService.updateCategory(dto);
    return "redirect:/categories";
}


}