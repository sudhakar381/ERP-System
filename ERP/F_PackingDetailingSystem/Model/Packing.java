package com.example.ERP.F_PackingDetailingSystem.Model;

import com.example.ERP.B_SalesProfitSystemOrderCreate.Model.SalesOrder;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@Entity
@Table(name="packing")
@Data
@AllArgsConstructor
public class Packing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Reference to Sales Order
    @ManyToOne
    @JoinColumn(name = "order_id")
    private SalesOrder order;

    private LocalDate packedDate;

    // Status: PENDING, PACKED, SHIPPED
    private String status;

    private String packedBy; // Employee Name / ID

    public Packing(Long orderId, String pending, String packedBy) {
    }
}
