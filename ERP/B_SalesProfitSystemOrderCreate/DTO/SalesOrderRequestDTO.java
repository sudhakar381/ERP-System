package com.example.ERP.B_SalesProfitSystemOrderCreate.DTO;

import lombok.Data;

import java.util.List;

@Data
public class SalesOrderRequestDTO {
    private String orderNumber;
    private Long customerId;
    private String status;
    private List<SalesOrderItemRequestDTO> items;
}

