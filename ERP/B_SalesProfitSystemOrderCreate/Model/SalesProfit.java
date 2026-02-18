package com.example.ERP.B_SalesProfitSystemOrderCreate.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name="sales_profit")
public class SalesProfit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @OneToOne
    @JoinColumn(name = "order_id")
    private SalesOrder order;


    private Double revenue;
    private Double cost;
    private Double profit;
}
