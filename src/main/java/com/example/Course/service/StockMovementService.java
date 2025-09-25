/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.service;

import com.example.Course.dto.StockMovementDto;
import com.example.Course.exception.InsufficientStockException;
import com.example.Course.model.MovementType;
import com.example.Course.model.Product;
import com.example.Course.model.StockMovement;
import com.example.Course.repository.ProductRepository;
import com.example.Course.repository.StockMovementRepository;
import com.example.Course.validator.StockValidator;
import jakarta.validation.ValidationException;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author leva_
 */
@Service
public class StockMovementService {
 @Autowired
    private StockMovementRepository stockMovementRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private StockValidator stockValidator;

    // === Регистрация прихода ===
    public void registerIncoming(StockMovementDto dto) {
        stockValidator.validate(dto);
        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ValidationException("Продукт не найден"));

        StockMovement movement = new StockMovement();
        movement.setProduct(product);
        movement.setType(MovementType.INCOMING);
        movement.setQuantity(dto.getQuantity());
        movement.setUnitPrice(dto.getUnitPrice());
        movement.setExpirationDate(dto.getExpirationDate());
        movement.setMovementDate(dto.getMovementDate());

        stockMovementRepository.save(movement);
    }

    // === Регистрация расхода ===
    public void registerOutgoing(StockMovementDto dto) {
        stockValidator.validate(dto);
        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ValidationException("Продукт не найден"));

        // Проверка наличия достаточного количества
        int currentStock = getCurrentStock(product.getId());
        if (dto.getQuantity() > currentStock) {
            throw new InsufficientStockException("Недостаточно товара на складе");
        }

        StockMovement movement = new StockMovement();
        movement.setProduct(product);
        movement.setType(MovementType.OUTGOING);
        movement.setQuantity(dto.getQuantity());
        movement.setUnitPrice(dto.getUnitPrice());
        movement.setExpirationDate(dto.getExpirationDate());
        movement.setMovementDate(dto.getMovementDate());

        stockMovementRepository.save(movement);
    }

    // === Получить все движения ===
    public List<StockMovementDto> getAllMovements() {
        return stockMovementRepository.findAll().stream()
                .map(m -> {
                    StockMovementDto dto = new StockMovementDto();
                    dto.setId(m.getId());
                    dto.setProductId(m.getProduct().getId());
                    dto.setType(m.getType());
                    dto.setQuantity(m.getQuantity());
                    dto.setUnitPrice(m.getUnitPrice());
                    dto.setExpirationDate(m.getExpirationDate());
                    dto.setMovementDate(m.getMovementDate());
                    dto.setName(m.getProduct().getName());
                    dto.setUnit(m.getProduct().getUnit());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    // === Получить движение по ID ===
    public StockMovementDto getMovementById(Long id) {
        StockMovement movement = stockMovementRepository.findById(id)
                .orElseThrow(() -> new ValidationException("Движение не найдено"));

        StockMovementDto dto = new StockMovementDto();
        dto.setId(movement.getId());
        dto.setProductId(movement.getProduct().getId());
        dto.setType(movement.getType());
        dto.setQuantity(movement.getQuantity());
        dto.setUnitPrice(movement.getUnitPrice());
        dto.setExpirationDate(movement.getExpirationDate());
        dto.setMovementDate(movement.getMovementDate());
        return dto;
    }

    // === Удалить движение ===
    public void deleteMovement(Long id) {
        stockMovementRepository.deleteById(id);
    }

    // === Получить текущий остаток ===
    public int getCurrentStock(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ValidationException("Продукт не найден"));

        int incoming = stockMovementRepository.findByProduct(product).stream()
                .filter(m -> m.getType() == MovementType.INCOMING)
                .mapToInt(StockMovement::getQuantity)
                .sum();

        int outgoing = stockMovementRepository.findByProduct(product).stream()
                .filter(m -> m.getType() == MovementType.OUTGOING)
                .mapToInt(StockMovement::getQuantity)
                .sum();

        return incoming - outgoing;
    }
    
    
    public void updateMovement(StockMovementDto dto) {
    stockValidator.validate(dto);

    StockMovement movement = stockMovementRepository.findById(dto.getId())
            .orElseThrow(() -> new ValidationException("Движение не найдено"));

    Product product = productRepository.findById(dto.getProductId())
            .orElseThrow(() -> new ValidationException("Продукт не найден"));

    movement.setProduct(product);
    movement.setType(dto.getType());
    movement.setQuantity(dto.getQuantity());
    movement.setUnitPrice(dto.getUnitPrice());
    movement.setExpirationDate(dto.getExpirationDate());
    movement.setMovementDate(dto.getMovementDate());

    stockMovementRepository.save(movement);
}
    public void registerMultiple(List<StockMovementDto> movements) {
    for (StockMovementDto dto : movements) {
        if (dto.getProductId() == null || dto.getQuantity() == null) {
            continue; // Пропуск пустых строк
        }
        if (dto.getType() == MovementType.INCOMING) {
            registerIncoming(dto); // Должен сохранять каждую запись
        } else {
            registerOutgoing(dto);
        }
    }
}
}


