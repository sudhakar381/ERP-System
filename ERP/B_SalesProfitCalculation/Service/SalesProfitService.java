package com.example.ERP.B_SalesProfitCalculation.Service;

import com.example.ERP.B_SalesProfitCalculation.DTO.SalesProfitDTO;
import com.example.ERP.B_SalesProfitCalculation.Repository.SalesProfitRepo;
import com.example.ERP.B_SalesProfitSystemOrderCreate.Repository.SalesProfitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.Serial;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SalesProfitService {
    private final SalesProfitRepo repository;

    public List<SalesProfitDTO> getProfitReport(
            LocalDate from, LocalDate to) {

        return repository.findProfitReport(from, to);
    }

    public SalesProfitDTO getProfitByProduct(
            Long productId, LocalDate from, LocalDate to) {

        return repository.findProfitByProduct(productId, from, to);
    }
}
