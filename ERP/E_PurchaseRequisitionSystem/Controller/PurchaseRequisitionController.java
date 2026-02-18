package com.example.ERP.E_PurchaseRequisitionSystem.Controller;

import com.example.ERP.E_PurchaseRequisitionSystem.DTO.PurchaseRequestDTO;
import com.example.ERP.E_PurchaseRequisitionSystem.Model.PurchaseRequisition;
import com.example.ERP.E_PurchaseRequisitionSystem.Service.PurchaseRequisitionService;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/purchase")
@AllArgsConstructor
public class PurchaseRequisitionController {
    private final PurchaseRequisitionService purchaseRequisitionService;
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @PostMapping("/request")
    public PurchaseRequisition create(@RequestBody PurchaseRequestDTO dto){
        return purchaseRequisitionService.createrequest(dto);
    }

    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @PostMapping("/{id}/approve")
    public PurchaseRequisition approve(@PathVariable Long id){
        return purchaseRequisitionService.approverequest(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @PostMapping("/{id}/reject")
    public PurchaseRequisition reject(@PathVariable Long id){
        return purchaseRequisitionService.rejectrequest(id);
    }
}
