
package com.example.Course.dto;

import java.util.ArrayList;
import java.util.List;


public class MultiStockMovementDto {
    // поле для фирменного "номера движения", если хочется,
    // но не обязательно (можно добавить для расширения)
    private List<StockMovementDto> movementList = new ArrayList<>();

    public List<StockMovementDto> getMovementList() { return movementList; }
    public void setMovementList(List<StockMovementDto> movementList) { this.movementList = movementList; }
}
