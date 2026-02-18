package com.example.ERP.I_StockTransfer.DTO;

import lombok.Data;

@Data
public class StockTransferRequestDTO {
    private Long productId;
    private int quantity;
    private String fromLocation;
    private String toLocation;
}
