/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.validator;

import com.example.Course.dto.ProductDto;
import jakarta.validation.ValidationException;
import java.time.LocalDate;
import org.springframework.stereotype.Component;

/**
 *
 * @author leva_
 */
@Component
public class ProductValidator {
    public void validate(ProductDto dto) {
        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new ValidationException("Название продукта не может быть пустым");
        }

        if (dto.getArticle() == null || dto.getArticle().trim().isEmpty()) {
            throw new ValidationException("Артикул продукта обязателен");
        }

        if (dto.getUnit() == null || dto.getUnit().trim().isEmpty()) {
            throw new ValidationException("Единица измерения обязательна");
        }

        if (dto.getMinStockLevel() == null || dto.getMinStockLevel() <= 0) {
            throw new ValidationException("Минимальный остаток должен быть положительным числом");
        }
        
        if (dto.getCategoryId() == null) {
            throw new ValidationException("Категория обязательна");
        }
    }
}
