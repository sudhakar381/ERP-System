package com.example.ERP.C_DemandProducts.Service;

import com.example.ERP.C_DemandProducts.DTO.HighDemandProductDTO;
import com.example.ERP.C_DemandProducts.Repository.OrderitemRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class SalesReportService {
    private final OrderitemRepository orderitemRepository;
    public List<HighDemandProductDTO> getdailyreport() {
       LocalDate today = LocalDate.now();
       return orderitemRepository.findHighDemandProducts(today,today);
    }

    public List<HighDemandProductDTO> getweeklyreport() {
        LocalDate today = LocalDate.now();
        return orderitemRepository.findHighDemandProducts(today.minusDays(7),today);
    }

    public List<HighDemandProductDTO> getmonthlyeport(){
        LocalDate today = LocalDate.now();
        return orderitemRepository.findHighDemandProducts(today.minusDays(30),today);
    }

}
