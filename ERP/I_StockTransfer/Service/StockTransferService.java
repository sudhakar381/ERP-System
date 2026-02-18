package com.example.ERP.I_StockTransfer.Service;

import com.example.ERP.I_StockTransfer.DTO.StockTransferRequestDTO;
import com.example.ERP.I_StockTransfer.Model.StockTransfer;
import com.example.ERP.I_StockTransfer.Repository.StockTransferRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class StockTransferService {
    private final StockTransferRepository repository;

    @Transactional
    public StockTransfer transferStock(StockTransferRequestDTO dto) {


// Step 1: Validate
        if (dto.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }


// Step 2: Reduce stock from source (Inventory module call)
// inventoryService.reduceStock(dto.getProductId(), dto.getQuantity(), dto.getFromLocation());


// Step 3: Add stock to destination
// inventoryService.addStock(dto.getProductId(), dto.getQuantity(), dto.getToLocation());


// Step 4: Save transfer record
        StockTransfer transfer = new StockTransfer();
        transfer.setProductId(dto.getProductId());
        transfer.setQuantity(dto.getQuantity());
        transfer.setFromLocation(dto.getFromLocation());
        transfer.setToLocation(dto.getToLocation());
        transfer.setTransferDate(LocalDateTime.now());
        transfer.setStatus("COMPLETED");
        return repository.save(transfer);
    }

}
