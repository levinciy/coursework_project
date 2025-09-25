
package com.example.Course.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "movements")
public class StockMovement {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    //@Column(name = "product")
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
    
    @Column(name = "type")
    @Enumerated(EnumType.STRING)
    private MovementType type;
    
    @Column(name = "quantity")
    private Integer quantity;
    
    @Column(name = "unitPrice")
    private Double unitPrice;
    
    @Column(name = "expirationDate")
    private LocalDate expirationDate;
    
    @Column(name = "movementDate")
    private LocalDate movementDate;
}
