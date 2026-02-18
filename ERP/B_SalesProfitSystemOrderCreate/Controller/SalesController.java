package com.example.ERP.B_SalesProfitSystemOrderCreate.Controller;

import com.example.ERP.B_SalesProfitSystemOrderCreate.DTO.SalesOrderRequestDTO;
import com.example.ERP.B_SalesProfitSystemOrderCreate.Model.SalesOrder;
import com.example.ERP.B_SalesProfitSystemOrderCreate.Service.SalesService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
@AllArgsConstructor
public class SalesController {

    private final SalesService service;

    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    @PostMapping("/orders")
    public SalesOrder placeOrder(@RequestBody SalesOrderRequestDTO dto) {
        return service.createOrder(dto);
    }

    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @GetMapping("/orders")
    public List<SalesOrder> getOrders() {
        return service.getAllOrders();
    }
}

