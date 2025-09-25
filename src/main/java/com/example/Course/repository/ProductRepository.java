/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Course.repository;

import com.example.Course.model.Product;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;



public interface ProductRepository extends JpaRepository<Product, Long> {

    Product findByArticle(String article);
    
    @Query("SELECT p FROM Product p WHERE p.name LIKE %:query% OR p.article LIKE %:query%")
    List<Product> searchByQuery(@Param("query") String query);
}