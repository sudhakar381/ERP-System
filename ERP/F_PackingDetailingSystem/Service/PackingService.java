package com.example.ERP.F_PackingDetailingSystem.Service;

import com.example.ERP.F_PackingDetailingSystem.Model.Packing;
import com.example.ERP.F_PackingDetailingSystem.Repository.PackingRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor

public class PackingService {

    private final PackingRepository repo;


    // Create packing record for a new order
    @Transactional
    public Packing createPacking(Long orderId, String packedBy) {
        Packing packing = new Packing(orderId, "PENDING", packedBy);
        return repo.save(packing);
    }

    // Update packing status
    @Transactional
    public Packing updateStatus(Long packingId, String newStatus) {
        Packing packing = repo.findById(packingId)
                .orElseThrow(() -> new RuntimeException("Packing record not found"));
        packing.setStatus(newStatus);
        return repo.save(packing);
    }

    // Get all pending packing
    public List<Packing> getPendingPacking() {
        return repo.findByStatus("PENDING");
    }

    // Get packing by order
    public List<Packing> getPackingByOrder(Long orderId) {
        return repo.findByOrder_Id(orderId);
    }
}
