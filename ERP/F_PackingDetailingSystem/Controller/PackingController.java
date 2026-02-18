package com.example.ERP.F_PackingDetailingSystem.Controller;

import com.example.ERP.F_PackingDetailingSystem.Model.Packing;
import com.example.ERP.F_PackingDetailingSystem.Service.PackingService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/packing")
@AllArgsConstructor
public class PackingController {
    private final PackingService service;


    //  Create packing for new order
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @PostMapping("/create")
    public Packing createPacking(@RequestParam Long orderId, @RequestParam String packedBy) {
        return service.createPacking(orderId, packedBy);
    }

    //  Update packing status
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @PutMapping("/{id}/status")
    public Packing updateStatus(@PathVariable Long id, @RequestParam String status) {
        return service.updateStatus(id, status);
    }

    //  Get pending packing
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @GetMapping("/pending")
    public List<Packing> getPendingPacking() {
        return service.getPendingPacking();
    }

    //  Get packing by order
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @GetMapping("/order/{orderId}")
    public List<Packing> getPackingByOrder(@PathVariable Long orderId) {
        return service.getPackingByOrder(orderId);
    }
}
