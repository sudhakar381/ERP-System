package com.example.ERP.E_PurchaseRequisitionSystem.Repository;
import com.example.ERP.E_PurchaseRequisitionSystem.Model.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VendorRepository extends JpaRepository<Vendor,Long> {
}
