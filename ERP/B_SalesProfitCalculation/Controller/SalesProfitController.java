package com.example.ERP.B_SalesProfitCalculation.Controller;

import com.example.ERP.B_SalesProfitCalculation.DTO.SalesProfitDTO;
import com.example.ERP.B_SalesProfitCalculation.Service.SalesProfitService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/sales-profit")
public class SalesProfitController {
    private final SalesProfitService service;

    // 🔹 Overall profit report
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @GetMapping("/report")
    public List<SalesProfitDTO> profitReport(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate from,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate to) {

        return service.getProfitReport(from, to);
    }

    // 🔹 Single product (SKU) profit
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @GetMapping("/product/{productId}")
    public SalesProfitDTO productProfit(
            @PathVariable Long productId,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate from,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate to) {

        return service.getProfitByProduct(productId, from, to);
    }
}
