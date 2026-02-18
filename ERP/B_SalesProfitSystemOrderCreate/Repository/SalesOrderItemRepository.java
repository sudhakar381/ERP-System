package com.example.ERP.B_SalesProfitSystemOrderCreate.Repository;

import com.example.ERP.B_SalesProfitSystemOrderCreate.Model.SalesOrderItem;
import com.example.ERP.C_DemandProducts.DTO.HighDemandProductDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalesOrderItemRepository extends JpaRepository<SalesOrderItem,Long> {
//    @Query("""
//            SELECT new com.example.ERP.C_DemandProducts.DTO.HighDemandProductDTO(
//                i.productId, SUM(i.quantity)
//            )
//            FROM SalesOrderItem i
//            JOIN i.order o
//            WHERE o.orderDate BETWEEN :from AND :to
//            GROUP BY i.productId
//            ORDER BY SUM(i.quantity) DESC
//
//    """)

//    @Query("""
//    SELECT new com.example.ERP.C_DemandProducts.DTO.HighDemandProductDTO(
//        i.product.id,
//        SUM(i.quantity)
//    )
//    FROM SalesOrderItem i
//    JOIN i.order o
//    WHERE o.orderDate BETWEEN :from AND :to
//    GROUP BY i.product.id
//    ORDER BY SUM(i.quantity) DESC
//""")
@Query("""
SELECT new com.example.ERP.C_DemandProducts.DTO.HighDemandProductDTO(
    i.productId,
    SUM(i.quantity)
)
FROM SalesOrderItem i
JOIN i.order o
WHERE o.orderDate BETWEEN :from AND :to
GROUP BY i.productId
ORDER BY SUM(i.quantity) DESC
""")
    List<HighDemandProductDTO> findHighDemandProducts();
}
