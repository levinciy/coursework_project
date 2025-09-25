/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {
    private Long id;

    @NotBlank(message = "Название продукта обязательно")
    private String name;

    @NotBlank(message = "Артикул обязателен")
    private String article;

    @NotBlank(message = "Единица измерения обязательна")
    private String unit;

    @NotNull(message = "Минимальный остаток обязателен")
    @Min(value = 0, message = "Минимальный остаток не может быть отрицательным")
    private Integer minStockLevel;
    
    @NotNull(message = "Категория обязательна")
    private Long categoryId;
}