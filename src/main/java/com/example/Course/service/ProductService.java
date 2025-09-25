/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.service;

/**
 *
 * @author leva_
 */
import com.example.Course.dto.ProductDto;
import com.example.Course.exception.DuplicateArticleException;
import com.example.Course.model.Category;

import com.example.Course.model.Product;
import com.example.Course.repository.ProductRepository;

import com.example.Course.validator.ProductValidator;
import jakarta.validation.ValidationException;
import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

     @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductValidator productValidator;
    @Autowired
    private CategoryService categoryService;

    // Получить все продукты
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Получить продукт по ID
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Продукт не найден"));
    }

    // Добавить продукт
    public Product addProduct(ProductDto dto) {
        if (productRepository.findByArticle(dto.getArticle()) != null) {
            throw new DuplicateArticleException("Продукт с артикулом " + dto.getArticle() + " уже существует");
        }

        productValidator.validate(dto);
        
        Category category = categoryService.getCategoryById(dto.getCategoryId());
        Product product = new Product();
        product.setName(dto.getName());
        product.setArticle(dto.getArticle());
        product.setUnit(dto.getUnit());
        product.setMinStockLevel(dto.getMinStockLevel());
        product.setCategory(category);
        return productRepository.save(product);
    }

    
    public Product updateProduct(Long id, ProductDto dto) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ValidationException("Продукт не найден"));

        if (!existingProduct.getArticle().equals(dto.getArticle()) &&
            productRepository.findByArticle(dto.getArticle()) != null) {
            throw new DuplicateArticleException("Продукт с артикулом " + dto.getArticle() + " уже существует");
        }

        productValidator.validate(dto);

        Category category = categoryService.getCategoryById(dto.getCategoryId());

        existingProduct.setName(dto.getName());
        existingProduct.setArticle(dto.getArticle());
        existingProduct.setUnit(dto.getUnit());
        existingProduct.setMinStockLevel(dto.getMinStockLevel());
        existingProduct.setCategory(category); 
        
        return productRepository.save(existingProduct);
    }

    
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
    
    public List<Product> searchProducts(String query) {
        if (query == null || query.trim().isEmpty()) {
            return Collections.emptyList();
        }
        return productRepository.searchByQuery(query.trim());
    }
}
