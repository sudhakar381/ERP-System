package com.example.ERP.D_InventoryStockAdjustmentSystem.Model;

import com.example.ERP.C_DemandProducts.Model.Product;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Data
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Product product;
    private int quantity;
    @Version//optimise locking
    private int version;
    @ManyToOne
    @JoinColumn(name="warehouse_id")
    private Warehouse warehouse;
}
