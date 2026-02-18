package com.example.ERP.C_DemandProducts.Controller;

import com.example.ERP.C_DemandProducts.DTO.HighDemandProductDTO;
import com.example.ERP.C_DemandProducts.Service.SalesReportService;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
@AllArgsConstructor
public class SalesReportController {
    private final SalesReportService salesReportService;
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @GetMapping("/daily")
    public List<HighDemandProductDTO> dailyreport(){
        return salesReportService.getdailyreport();
    }

    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @GetMapping("/weekly")
    public List<HighDemandProductDTO> weeklyreport(){
        return salesReportService.getweeklyreport();
    }

    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @GetMapping("/monthly")
    public List<HighDemandProductDTO> monthlyreport(){
        return salesReportService.getmonthlyeport();
    }
}
