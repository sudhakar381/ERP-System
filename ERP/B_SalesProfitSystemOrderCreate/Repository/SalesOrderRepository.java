package com.example.ERP.B_SalesProfitSystemOrderCreate.Repository;

import com.example.ERP.B_SalesProfitSystemOrderCreate.Model.SalesOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalesOrderRepository extends JpaRepository<SalesOrder,Long> {
}
