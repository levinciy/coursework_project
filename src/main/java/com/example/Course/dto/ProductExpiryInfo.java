/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.dto;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 *
 * @author leva_
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductExpiryInfo {
    private String productName;
    private String productArticle;
    private LocalDate expirationDate;
    private Integer quantity;
    private String unit;
    private Integer daysUntilExpiry;
}
