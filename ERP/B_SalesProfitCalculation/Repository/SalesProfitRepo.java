package com.example.ERP.B_SalesProfitCalculation.Repository;

import com.example.ERP.B_SalesProfitCalculation.DTO.SalesProfitDTO;
import com.example.ERP.B_SalesProfitSystemOrderCreate.Model.SalesOrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface SalesProfitRepo extends JpaRepository<SalesOrderItem,Long> {

    // 🔹 Product-wise profit (date range)
    @Query("""
        SELECT new com.example.ERP.B_SalesProfitCalculation.DTO.SalesProfitDTO(
            i.productId,
            SUM(i.quantity),
            SUM(i.quantity * i.sellingPrice),
            SUM(i.quantity * i.costPrice),
            SUM((i.sellingPrice - i.costPrice) * i.quantity),
            (SUM((i.sellingPrice - i.costPrice) * i.quantity)
             / SUM(i.quantity * i.sellingPrice)) * 100
        )
        FROM SalesOrderItem i
        WHERE i.order.orderDate BETWEEN :from AND :to
        GROUP BY i.productId
    """)
    List<SalesProfitDTO> findProfitReport(
            @Param("from") LocalDate from,
            @Param("to") LocalDate to
    );

    // 🔹 Single product profit
    @Query("""
        SELECT new com.example.ERP.B_SalesProfitCalculation.DTO.SalesProfitDTO(
            i.productId,
            SUM(i.quantity),
            SUM(i.quantity * i.sellingPrice),
            SUM(i.quantity * i.costPrice),
            SUM((i.sellingPrice - i.costPrice) * i.quantity),
            (SUM((i.sellingPrice - i.costPrice) * i.quantity)
             / SUM(i.quantity * i.sellingPrice)) * 100
        )
        FROM SalesOrderItem i
        WHERE i.productId = :productId
          AND i.order.orderDate BETWEEN :from AND :to
        GROUP BY i.productId
    """)
    SalesProfitDTO findProfitByProduct(
            @Param("productId") Long productId,
            @Param("from") LocalDate from,
            @Param("to") LocalDate to
    );
}
