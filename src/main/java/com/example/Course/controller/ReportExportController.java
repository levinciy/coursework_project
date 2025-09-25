/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.controller;

/**
 *
 * @author leva_
 */
import com.example.Course.dto.CategoryStockInfo;
import com.example.Course.service.ReportService;
import com.example.Course.dto.MovementReportItem;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/reports")
public class ReportExportController {

    @Autowired
    private ReportService reportService;

    // === Экспорт в Excel ===
    @GetMapping("/export/excel")
    public void exportToExcel(
            @RequestParam("startDate") LocalDate startDate,
            @RequestParam("endDate") LocalDate endDate,
            HttpServletResponse response) throws IOException {

        List<MovementReportItem> reportItems = reportService.generateMovementReport(startDate, endDate);
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Движения");

        // Заголовки
        Row headerRow = sheet.createRow(0);
        Cell header1 = headerRow.createCell(0); header1.setCellValue("Продукт");
        Cell header2 = headerRow.createCell(1); header2.setCellValue("Артикул");
        Cell header3 = headerRow.createCell(2); header3.setCellValue("Количество");
        Cell header4 = headerRow.createCell(3); header4.setCellValue("Дата");

        // Данные
        int rowNum = 1;
        for (MovementReportItem item : reportItems) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(item.getProductName());
            row.createCell(1).setCellValue(item.getArticle());
            row.createCell(2).setCellValue(item.getQuantityWithSign());
            row.createCell(3).setCellValue(item.getMovementDate().toString());
        }

        // Отправка файла
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=report-" + startDate + "-" + endDate + ".xlsx");

        workbook.write(response.getOutputStream());
        workbook.close();
    }
    
    @GetMapping("/grouped-by-product/excel")
public void exportGroupedByProductToExcel(
        @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
        @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
        HttpServletResponse response) throws IOException {

    List<MovementReportItem> reportItems = reportService.generateReportGroupedByProduct(startDate, endDate);
    Workbook workbook = new XSSFWorkbook();
    Sheet sheet = workbook.createSheet("По продуктам");

    // Заголовки
    Row headerRow = sheet.createRow(0);
    headerRow.createCell(0).setCellValue("Продукт");
    headerRow.createCell(1).setCellValue("Артикул");
    headerRow.createCell(2).setCellValue("Приход");
    headerRow.createCell(3).setCellValue("Расход");
    headerRow.createCell(4).setCellValue("Итого");

    // Данные
    int rowNum = 1;
    for (MovementReportItem item : reportItems) {
        Row row = sheet.createRow(rowNum++);
        row.createCell(0).setCellValue(item.getProductName());
        row.createCell(1).setCellValue(item.getArticle());
        row.createCell(2).setCellValue(item.getIncomingQuantity());
        row.createCell(3).setCellValue(item.getOutgoingQuantity());
        row.createCell(4).setCellValue(item.getIncomingQuantity() - item.getOutgoingQuantity());
    }

    // Отправка файла
    response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    response.setHeader("Content-Disposition", "attachment; filename=grouped-by-product-" + startDate + "-" + endDate + ".xlsx");

    workbook.write(response.getOutputStream());
    workbook.close();
}

@GetMapping("/grouped-by-date/excel")
public void exportGroupedByDateToExcel(
        @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
        @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
        HttpServletResponse response) throws IOException {

    List<MovementReportItem> reportItems = reportService.generateReportGroupedByDate(startDate, endDate);
    Workbook workbook = new XSSFWorkbook();
    Sheet sheet = workbook.createSheet("По датам");

    // Заголовки
    Row headerRow = sheet.createRow(0);
    headerRow.createCell(0).setCellValue("Дата");
    headerRow.createCell(1).setCellValue("Приход");
    headerRow.createCell(2).setCellValue("Расход");
    headerRow.createCell(3).setCellValue("Итого");

    // Данные
    int rowNum = 1;
    for (MovementReportItem item : reportItems) {
        Row row = sheet.createRow(rowNum++);
        row.createCell(0).setCellValue(item.getMovementDate().toString());
        row.createCell(1).setCellValue(item.getIncomingQuantity());
        row.createCell(2).setCellValue(item.getOutgoingQuantity());
        row.createCell(3).setCellValue(item.getIncomingQuantity() - item.getOutgoingQuantity());
    }

    // Отправка файла
    response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    response.setHeader("Content-Disposition", "attachment; filename=grouped-by-date-" + startDate + "-" + endDate + ".xlsx");

    workbook.write(response.getOutputStream());
    workbook.close();
}


@GetMapping("/grouped-by-category/excel")
public void exportCategoryReportToExcel(
    @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
    @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
    HttpServletResponse response) throws IOException {
    
    List<CategoryStockInfo> report = reportService.getStockByCategory(startDate, endDate);
    Workbook workbook = new XSSFWorkbook();
    Sheet sheet = workbook.createSheet("Отчет по категориям");

    // Заголовки
    Row headerRow = sheet.createRow(0);
    headerRow.createCell(0).setCellValue("Категория");
    headerRow.createCell(1).setCellValue("Приход");
    headerRow.createCell(2).setCellValue("Расход");
    headerRow.createCell(3).setCellValue("Остаток");

    // Данные
    int rowNum = 1;
    for (CategoryStockInfo item : report) {
        Row row = sheet.createRow(rowNum++);
        row.createCell(0).setCellValue(item.getCategoryName());
        row.createCell(1).setCellValue(item.getIncoming());
        row.createCell(2).setCellValue(item.getOutgoing());
        row.createCell(3).setCellValue(item.getBalance());
    }

    // Отправка файла
    response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    response.setHeader("Content-Disposition", "attachment; filename=category-report-" + startDate + "-" + endDate + ".xlsx");
    workbook.write(response.getOutputStream());
    workbook.close();
}
}