package com.example.ERP.E_PurchaseRequisitionSystem.Repository;
import com.example.ERP.E_PurchaseRequisitionSystem.Model.PurchaseRequisition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PurchaseRequisitionRepository extends JpaRepository<PurchaseRequisition,Long> {
}
