package com.example.ERP.D_InventoryStockAdjustmentSystem.DTO;

import lombok.Data;

@Data
public class StockAdjustmentRequest {
    private Long productid;
    private Long warehouseid;
    private int adjustmentQuantity;

}
