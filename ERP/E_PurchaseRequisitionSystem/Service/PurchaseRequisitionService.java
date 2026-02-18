package com.example.ERP.E_PurchaseRequisitionSystem.Service;

import com.example.ERP.E_PurchaseRequisitionSystem.DTO.PurchaseRequestDTO;
import com.example.ERP.E_PurchaseRequisitionSystem.Model.PurchaseRequisition;
import com.example.ERP.E_PurchaseRequisitionSystem.Model.RequisitionStatus;
import com.example.ERP.E_PurchaseRequisitionSystem.Model.Vendor;
import com.example.ERP.E_PurchaseRequisitionSystem.Repository.PurchaseRequisitionRepository;
import com.example.ERP.E_PurchaseRequisitionSystem.Repository.VendorRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@AllArgsConstructor
public class PurchaseRequisitionService {
    public final PurchaseRequisitionRepository purchaseRequisitionRepository;
    public final VendorRepository vendorRepository;

    @Transactional
    public PurchaseRequisition createrequest(PurchaseRequestDTO dto) {
        Vendor vendor = vendorRepository.findById(dto.getVendorid())
                .orElseThrow(()-> new RuntimeException("Vendor not found"));

        PurchaseRequisition req = new PurchaseRequisition();
       // req.setProductid(dto.getProductid());
        req.setRequestedquantity(dto.getQuantity());
        req.setRequestdate(LocalDate.now());
        req.setStatus(RequisitionStatus.CREATED);

        return purchaseRequisitionRepository.save(req);
    }

    @Transactional
    public PurchaseRequisition approverequest(Long id) {
        PurchaseRequisition req = purchaseRequisitionRepository.findById(id)
                .orElseThrow(()->
                new RuntimeException("Request Not Found"));
                req.setStatus(RequisitionStatus.APPROVED);
                return req;
    }

    @Transactional
    public PurchaseRequisition rejectrequest(Long id) {
        PurchaseRequisition req = purchaseRequisitionRepository.findById(id)
                .orElseThrow(()->
        new RuntimeException("Request Not Found"));
        req.setStatus(RequisitionStatus.REJECTED);
        return req;
    }
}
