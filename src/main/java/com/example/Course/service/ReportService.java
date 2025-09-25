/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.service;

import com.example.Course.dto.CategoryStockInfo;
import com.example.Course.dto.MovementReportItem;
import com.example.Course.dto.ProductExpiryInfo;
import com.example.Course.dto.ProductStockInfo;
import com.example.Course.model.MovementType;
import com.example.Course.model.Product;
import com.example.Course.model.StockMovement;
import com.example.Course.repository.ProductRepository;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.Course.repository.StockMovementRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author leva_
 */
@Service
public class ReportService {

    @Autowired
    private StockMovementRepository stockMovementRepository;

    @Autowired
    private ProductRepository productRepository;

    // === Отчет: Движения за период ===
    public List<MovementReportItem> generateMovementReport(LocalDate startDate, LocalDate endDate) {
    List<StockMovement> movements = stockMovementRepository.findByMovementDateBetween(startDate, endDate);

    return movements.stream()
        .map(m -> {
            MovementReportItem item = new MovementReportItem();
            item.setProductName(m.getProduct().getName());
            item.setArticle(m.getProduct().getArticle());
            item.setMovementDate(m.getMovementDate());

            if (m.getType() == MovementType.INCOMING) {
                item.setIncomingQuantity(m.getQuantity());
                item.setOutgoingQuantity(0);
            } else {
                item.setIncomingQuantity(0);
                item.setOutgoingQuantity(m.getQuantity());
            }

            item.setQuantityWithSign(); // Вызов метода для формирования строки
            return item;
        })
        .collect(Collectors.toList());
}
    
    public List<MovementReportItem> generateReportGroupedByProduct(LocalDate startDate, LocalDate endDate) {
    List<StockMovement> movements = stockMovementRepository.findByMovementDateBetween(startDate, endDate);

    Map<String, MovementReportItem> productMap = new HashMap<>();

    for (StockMovement m : movements) {
        String key = m.getProduct().getId() + "-" + m.getProduct().getName();
        MovementReportItem item = productMap.computeIfAbsent(key, k -> {
            MovementReportItem newItem = new MovementReportItem();
            newItem.setProductName(m.getProduct().getName());
            newItem.setArticle(m.getProduct().getArticle());
            newItem.setIncomingQuantity(0);
            newItem.setOutgoingQuantity(0);
            return newItem;
        });

        if (m.getType() == MovementType.INCOMING) {
            item.setIncomingQuantity(item.getIncomingQuantity() + m.getQuantity());
        } else {
            item.setOutgoingQuantity(item.getOutgoingQuantity() + m.getQuantity());
        }
    }

    return new ArrayList<>(productMap.values());
}
    
    public List<MovementReportItem> generateReportGroupedByDate(LocalDate startDate, LocalDate endDate) {
    List<StockMovement> movements = stockMovementRepository.findByMovementDateBetween(startDate, endDate);

    Map<LocalDate, MovementReportItem> dateMap = new HashMap<>();

    for (StockMovement m : movements) {
        LocalDate date = m.getMovementDate();
        MovementReportItem item = dateMap.computeIfAbsent(date, d -> {
            MovementReportItem newItem = new MovementReportItem();
            newItem.setMovementDate(d);
            newItem.setIncomingQuantity(0);
            newItem.setOutgoingQuantity(0);
            return newItem;
        });

        if (m.getType() == MovementType.INCOMING) {
            item.setIncomingQuantity(item.getIncomingQuantity() + m.getQuantity());
        } else {
            item.setOutgoingQuantity(item.getOutgoingQuantity() + m.getQuantity());
        }
    }

    return new ArrayList<>(dateMap.values());
}

    // === Отчет: Текущие остатки ===
    public List<ProductStockInfo> getCurrentBalances() {
    return productRepository.findAll().stream()
        .map(product -> {
            ProductStockInfo info = new ProductStockInfo();
            info.setProductName(product.getName());
            info.setProductArticle(product.getArticle());
            info.setMinStockLevel(product.getMinStockLevel());
            info.setUnit(product.getUnit());

            int incoming = stockMovementRepository.findByProductAndType(product, MovementType.INCOMING);
            int outgoing = stockMovementRepository.findByProductAndType(product, MovementType.OUTGOING);

            info.setCurrentStock(incoming - outgoing);
            info.setBelowMinStock(info.getCurrentStock() < product.getMinStockLevel());

            return info;
        })
        .collect(Collectors.toList());
}

    // === Отчет: Продукты с истекающим сроком ===
    public List<ProductExpiryInfo> getProductsNearExpiry(LocalDate thresholdDate) {
        return stockMovementRepository.findByExpirationDateBefore(thresholdDate).stream()
            .map(pm -> {
                ProductExpiryInfo info = new ProductExpiryInfo();
                info.setProductName(pm.getProduct().getName());
                info.setProductArticle(pm.getProduct().getArticle());
                info.setExpirationDate(pm.getExpirationDate());
                info.setQuantity(pm.getQuantity());
                info.setUnit(pm.getProduct().getUnit());
                info.setDaysUntilExpiry((int) ChronoUnit.DAYS.between(LocalDate.now(), pm.getExpirationDate()));
                return info;
            })
            .collect(Collectors.toList());
    }

    // === Отчет: Продукты ниже минимального остатка ===
    public List<ProductStockInfo> getProductsBelowMinStock() {
        return getCurrentBalances().stream()
            .filter(info -> Boolean.TRUE.equals(info.getBelowMinStock()))
            .collect(Collectors.toList());
    }
    
    public List<CategoryStockInfo> getStockByCategory(LocalDate startDate, LocalDate endDate) {
    List<Object[]> result = stockMovementRepository.groupByCategory(startDate, endDate);
    return result.stream().map(obj -> {
        CategoryStockInfo info = new CategoryStockInfo();
        info.setCategoryName((String) obj[0]);
        info.setIncoming(((Number) obj[1]).intValue());
        info.setOutgoing(((Number) obj[2]).intValue());
        info.setBalance(info.getIncoming() - info.getOutgoing());
        return info;
    }).collect(Collectors.toList());
}
    
}
