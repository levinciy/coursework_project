/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.validator;

/**
 *
 * @author leva_
 */
import com.example.Course.dto.StockMovementDto;
import jakarta.validation.ValidationException;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class StockValidator {

    public void validate(StockMovementDto dto) {
        if (dto.getProductId() == null) {
            throw new ValidationException("Продукт обязателен");
        }
        if (dto.getType() == null) {
            throw new ValidationException("Тип операции обязателен");
        }
        if (dto.getQuantity() == null || dto.getQuantity() <= 0) {
            throw new ValidationException("Количество должно быть положительным");
        }
        if (dto.getUnitPrice() == null || dto.getUnitPrice() <= 0) {
            throw new ValidationException("Цена должна быть положительной");
        }
        if (dto.getMovementDate() == null || dto.getMovementDate().isAfter(LocalDate.now())) {
            throw new ValidationException("Дата движения не может быть в будущем");
        }
        if (dto.getExpirationDate() == null || dto.getExpirationDate().isBefore(dto.getMovementDate())) {
            throw new ValidationException("Срок годности не может быть раньше даты движения");
        }
    }
}