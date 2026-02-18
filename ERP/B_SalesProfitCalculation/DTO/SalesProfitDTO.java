package com.example.ERP.B_SalesProfitCalculation.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class SalesProfitDTO {
    private Long productId;
    private Long totalQuantity;
    private Double revenue;
    private Double cost;
    private Double profit;
    private Double profitMargin; // %
}
