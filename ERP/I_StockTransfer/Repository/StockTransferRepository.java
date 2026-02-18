package com.example.ERP.I_StockTransfer.Repository;

import com.example.ERP.I_StockTransfer.Model.StockTransfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

@Repository
public interface StockTransferRepository extends JpaRepository<StockTransfer,Long> {

}
