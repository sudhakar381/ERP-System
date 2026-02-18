package com.example.ERP.I_StockTransfer.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name="stock_transfer")
@Data
public class StockTransfer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;;
    private Long productId;
    private int quantity;

    private String fromLocation;
    private String toLocation;

    private LocalDateTime transferDate;


    private String status; // CREATED, COMPLETED

}
