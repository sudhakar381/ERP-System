package com.example.ERP.B_SalesProfitSystemOrderCreate.DTO;

import lombok.Data;

@Data
public class SalesOrderItemRequestDTO {
    private Long productId;
    private Integer quantity;
}
