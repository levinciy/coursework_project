
package com.example.Course.dto;

import com.example.Course.model.MovementType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StockMovementDto {
    private Long id;

    @NotNull(message = "Продукт обязателен")
    private Long productId; 

    @NotNull(message = "Тип операции обязателен")
    private MovementType type;

    @NotNull(message = "Количество обязательно")
    @Min(value = 1, message = "Количество должно быть положительным")
    private Integer quantity;

    @NotNull(message = "Цена за единицу обязательна")
    @Min(value = 0, message = "Цена не может быть отрицательной")
    private Double unitPrice;

    @NotNull(message = "Срок годности обязателен")
    private LocalDate expirationDate;

    @NotNull(message = "Дата операции обязательна")
    private LocalDate movementDate;
    
    private String name;
    
    private String unit;
}