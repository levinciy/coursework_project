
package com.example.Course.dto;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovementReportItem {
    private String productName;
    private String article;
    private Integer incomingQuantity;
    private Integer outgoingQuantity;
    private LocalDate movementDate;
    
    private String quantityWithSign;


    public void setQuantityWithSign() {
        if (incomingQuantity > 0) {
            this.quantityWithSign = "+" + incomingQuantity;
        } else if (outgoingQuantity > 0) {
            this.quantityWithSign = "-" + outgoingQuantity;
        }
    }
    
}
