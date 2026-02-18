package com.example.ERP.E_PurchaseRequisitionSystem.DTO;

import lombok.Data;

@Data
public class PurchaseRequestDTO {
    private Long productid;
    private int quantity;
    private Long vendorid;
}
