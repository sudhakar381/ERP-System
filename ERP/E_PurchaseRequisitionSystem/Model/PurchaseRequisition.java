package com.example.ERP.E_PurchaseRequisitionSystem.Model;

import com.example.ERP.C_DemandProducts.Model.Product;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="purchase_requisition")
public class PurchaseRequisition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Product product;
    private LocalDate requestdate;
    private int requestedquantity;
    @Enumerated(EnumType.STRING)
    RequisitionStatus status;
    @ManyToOne
    private Vendor vendor;

}
