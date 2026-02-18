package com.example.ERP.D_InventoryStockAdjustmentSystem.Controller;

import com.example.ERP.D_InventoryStockAdjustmentSystem.DTO.StockAdjustmentRequest;
import com.example.ERP.D_InventoryStockAdjustmentSystem.Model.Inventory;
import com.example.ERP.D_InventoryStockAdjustmentSystem.Service.InventoryService;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/inventory")
public class InventoryController {
    InventoryService inventoryService;

    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @PutMapping("/adjust")
    public Inventory adjuststock(@RequestBody StockAdjustmentRequest request){
        return inventoryService.adjuststock(request);

    }

}
