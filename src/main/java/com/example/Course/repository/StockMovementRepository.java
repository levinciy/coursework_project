/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.repository;

import com.example.Course.model.MovementType;
import com.example.Course.model.Product;
import com.example.Course.model.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;


import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {

    List<StockMovement> findByMovementDate(LocalDate date);

    List<StockMovement> findByProduct(Product product);
    
    @Query("SELECT m FROM StockMovement m WHERE m.movementDate BETWEEN :startDate AND :endDate")
    List<StockMovement> findByMovementDateBetween(
    @Param("startDate") LocalDate startDate,
    @Param("endDate") LocalDate endDate
    );


    @Query("SELECT COALESCE(SUM(m.quantity), 0) FROM StockMovement m " +
       "WHERE m.product = :product AND m.type = :type")
Integer findByProductAndType(@Param("product") Product product, 
                             @Param("type") MovementType type);

    // Поиск по сроку годности
    @Query("SELECT m FROM StockMovement m WHERE m.expirationDate < :thresholdDate")
    List<StockMovement> findByExpirationDateBefore(@Param("thresholdDate") LocalDate thresholdDate);
    
    @Query("SELECT c.name, " +
       "SUM(CASE WHEN m.type = 'INCOMING' THEN m.quantity ELSE 0 END), " +
       "SUM(CASE WHEN m.type = 'OUTGOING' THEN m.quantity ELSE 0 END) " +
       "FROM StockMovement m JOIN m.product p JOIN p.category c " +
       "WHERE m.movementDate BETWEEN :startDate AND :endDate " +
       "GROUP BY c.name")
List<Object[]> groupByCategory(@Param("startDate") LocalDate startDate, 
                               @Param("endDate") LocalDate endDate);
}
