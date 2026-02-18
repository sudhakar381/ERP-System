package com.example.ERP.B_SalesProfitSystemOrderCreate.Model;

import com.example.ERP.C_DemandProducts.Model.Product;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="Sales_order_item")
public class SalesOrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;
    private Integer quantity;
    private Double sellingPrice;
    private Double costPrice;


    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "order_id")
    @JsonBackReference
    private SalesOrder order;
}
