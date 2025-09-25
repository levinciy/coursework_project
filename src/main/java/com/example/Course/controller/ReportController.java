/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.controller;

import com.example.Course.dto.CategoryStockInfo;
import com.example.Course.dto.MovementReportItem;
import com.example.Course.dto.ProductExpiryInfo;
import com.example.Course.dto.ProductStockInfo;
import com.example.Course.dto.ReportFilterDto;
import com.example.Course.service.ReportService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @author leva_
 */
@Controller
@RequestMapping("/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    // === GET: Форма для фильтрации дат ===
    @GetMapping("/movement")
    public String showMovementReportForm(Model model) {
        model.addAttribute("filterDto", new ReportFilterDto());
        return "reports/movement-report-form";
    }

    // === POST: Сформировать отчет по периоду ===
    @PostMapping("/movement")
    public String generateMovementReport(
            @ModelAttribute("filterDto") ReportFilterDto filter,
            BindingResult result,
            Model model) {

        LocalDate startDate = filter.getStartDate();
        LocalDate endDate = filter.getEndDate();

        // Нормализация дат
        if (startDate == null) startDate = LocalDate.of(2000, 1, 1);
        if (endDate == null) endDate = LocalDate.now();
        if (startDate.isAfter(endDate)) {
            LocalDate temp = endDate;
            endDate = startDate;
            startDate = temp;
        }

        List<MovementReportItem> reportItems = reportService.generateMovementReport(startDate, endDate);
        model.addAttribute("report", reportItems);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);

        return "reports/movement-report";
    }

    // === GET: Отчет по продуктам ===
    @GetMapping("/grouped-by-product")
    public String generateReportGroupedByProduct(
            @RequestParam("startDate") LocalDate startDate,
            @RequestParam("endDate") LocalDate endDate,
            Model model) {

        List<MovementReportItem> reportItems = reportService.generateReportGroupedByProduct(startDate, endDate);
        model.addAttribute("report", reportItems);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        return "reports/grouped-by-product";
    }

    // === GET: Отчет по датам ===
    @GetMapping("/grouped-by-date")
    public String generateReportGroupedByDate(
            @RequestParam("startDate") LocalDate startDate,
            @RequestParam("endDate") LocalDate endDate,
            Model model) {

        List<MovementReportItem> reportItems = reportService.generateReportGroupedByDate(startDate, endDate);
        model.addAttribute("report", reportItems);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        return "reports/grouped-by-date";
    }
    
    
    @GetMapping("/grouped-by-category")
public String getReportByCategory(
    @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
    @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
    Model model) {
    
    List<CategoryStockInfo> report = reportService.getStockByCategory(startDate, endDate);
    model.addAttribute("report", report);
    model.addAttribute("startDate", startDate);
    model.addAttribute("endDate", endDate);
    return "reports/grouped-by-category";
}

    // === Отчет: Текущие остатки ===
    @GetMapping("/balances")
    public String getCurrentBalances(Model model) {
        List<ProductStockInfo> balances = reportService.getCurrentBalances();
        model.addAttribute("balances", balances);
        return "reports/balances";
    }

    // === Отчет: Продукты с истекающим сроком ===
    @GetMapping("/expiry")
    public String getProductsNearExpiry(Model model) {
        List<ProductExpiryInfo> expiryProducts = reportService.getProductsNearExpiry(LocalDate.now().plusDays(7));
        model.addAttribute("expiryProducts", expiryProducts);
        return "reports/expiry";
    }

    // === Отчет: Продукты ниже минимального остатка ===
    @GetMapping("/low-stock")
    public String getProductsBelowMinStock(Model model) {
        List<ProductStockInfo> lowStock = reportService.getProductsBelowMinStock();
        model.addAttribute("lowStock", lowStock);
        return "reports/low-stock";
    }
    
    @GetMapping("/excel")
public String showExcelExportButton(Model model) {
    model.addAttribute("startDate", LocalDate.now().minusDays(30));
    model.addAttribute("endDate", LocalDate.now());
    return "reports/movement-report"; 
}
}