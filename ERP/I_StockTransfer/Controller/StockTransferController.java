package com.example.ERP.I_StockTransfer.Controller;

import com.example.ERP.I_StockTransfer.DTO.StockTransferRequestDTO;
import com.example.ERP.I_StockTransfer.Model.StockTransfer;
import com.example.ERP.I_StockTransfer.Service.StockTransferService;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stock-transfer")
@AllArgsConstructor
public class StockTransferController {
    private final StockTransferService service;

    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @PostMapping
    public StockTransfer transfer(@RequestBody StockTransferRequestDTO dto) {
        return service.transferStock(dto);
    }
}
