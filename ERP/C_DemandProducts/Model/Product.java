package com.example.ERP.C_DemandProducts.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String productCode;   // P001, SKU-1001

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double sellingPrice;

    @Column(nullable = false)
    private Double costPrice;

    @Column(nullable = false)
    private Integer stockQuantity;

    private Boolean active = true;
}
