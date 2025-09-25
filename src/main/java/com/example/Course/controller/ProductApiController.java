/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.controller;

import com.example.Course.dto.ProductResponseDto;
import com.example.Course.model.Product;
import com.example.Course.service.ProductService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author leva_
 */
@RestController
@RequestMapping("/api/products")
public class ProductApiController {
    @Autowired
    private ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getAllProducts(
        @RequestParam(required = false) String search) {
        
        List<Product> products = search == null ? 
            productService.getAllProducts() : 
            productService.searchProducts(search);

        List<ProductResponseDto> dtos = products.stream()
            .map(p -> {
                ProductResponseDto dto = new ProductResponseDto();
                dto.setId(p.getId());
                dto.setName(p.getName());
                dto.setArticle(p.getArticle());
                dto.setUnit(p.getUnit());
                dto.setCategoryName(p.getCategory().getName());
                dto.setMinStockLevel(p.getMinStockLevel());
                return dto;
            })
            .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }
}