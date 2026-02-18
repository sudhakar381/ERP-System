package com.example.ERP.C_DemandProducts.Repository;

import com.example.ERP.C_DemandProducts.DTO.HighDemandProductDTO;
import com.example.ERP.C_DemandProducts.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface OrderitemRepository extends JpaRepository<Order,Long> {

//    @Query("SELECT new com.example.ERP.C_DemandProducts.DTO.HighDemandProductDTO(" +
//            "i.productId, SUM(i.quantity)) " +
//            "FROM SalesOrderItem i " +
//            "JOIN i.order o " +
//            "WHERE o.orderDate BETWEEN :from AND :to " +
//            "GROUP BY i.productId " +
//            "ORDER BY SUM(i.quantity) DESC")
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
    List<HighDemandProductDTO> findHighDemandProducts(@Param("from") LocalDate from,@Param("to") LocalDate to);
}
