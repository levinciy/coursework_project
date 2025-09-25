/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.dto;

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
public class ProductStockInfo {
     private String productName;
    private String productArticle;
    private Integer currentStock;
    private Integer minStockLevel;
    private String unit;
    private Boolean belowMinStock;
    
//    public Boolean getBelowMinStock() {
//        return belowMinStock != null && belowMinStock;
//    }
}
