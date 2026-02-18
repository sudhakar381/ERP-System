package com.example.ERP.D_InventoryStockAdjustmentSystem.Service;

import com.example.ERP.D_InventoryStockAdjustmentSystem.DTO.StockAdjustmentRequest;
import com.example.ERP.D_InventoryStockAdjustmentSystem.Model.Inventory;
import com.example.ERP.D_InventoryStockAdjustmentSystem.Model.Warehouse;
import com.example.ERP.D_InventoryStockAdjustmentSystem.Repository.InventoryRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class InventoryService {
    private final InventoryRepository inventoryRepository;

    @Transactional
    public Inventory adjuststock(StockAdjustmentRequest request) {
        Inventory inventory = inventoryRepository.findByProduct_IdAndWarehouse_Id(request.getProductid(),request.getWarehouseid())
                .orElseGet(()->
        {
                Inventory newInventory =new Inventory();
            //    newInventory.setProductid(request.getProductid());
                newInventory.setQuantity(0);

                Warehouse warehouse = new Warehouse();
                warehouse.setId(request.getWarehouseid());
                newInventory.setWarehouse(warehouse);
                return newInventory;
        });

        int newQty = inventory.getQuantity()+request.getAdjustmentQuantity();
        if(newQty<0){
            throw new RuntimeException("Insufficient stock");
        }

        inventory.setQuantity(newQty);
        return inventoryRepository.save(inventory);
    }
}
