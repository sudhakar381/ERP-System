package com.example.ERP.B_SalesProfitSystemOrderCreate.Repository;

import com.example.ERP.B_SalesProfitSystemOrderCreate.Model.SalesProfit;
import com.example.ERP.C_DemandProducts.DTO.HighDemandProductDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalesProfitRepository extends JpaRepository<SalesProfit,Long> {

}
