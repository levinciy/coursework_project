
package com.example.Course.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "products")
public class Product {
    @Column(name = "id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name")
    private String name;
    @Column(name = "article", unique = true)
    private String article;
    @Column(name = "unit")
    private String unit;
    @Column(name = "min_stock_level")
    private Integer minStockLevel;
    
    @ManyToOne
    @OnDelete(action = OnDeleteAction.SET_NULL) 
    @JoinColumn(name = "category_id")
    private Category category;
}
