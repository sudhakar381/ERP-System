package com.example.ERP.H_Delivery.Controller;

import com.example.ERP.H_Delivery.DTO.DeliveryStatusRequest;
import com.example.ERP.H_Delivery.Model.Delivery;
import com.example.ERP.H_Delivery.Service.ProductDeliveryService;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
@Data
public class ProductDeliveryController {
    private final ProductDeliveryService deliveryService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    public Delivery save(@RequestBody Delivery delivery){
        return deliveryService.saveDelivery(delivery);
    }
    @GetMapping
    public List<Delivery> getDeliveries(@RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE)
                                            LocalDate from , @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate to){
        return deliveryService.getDeliveriesByDateRange(from,to);
    }
    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    public Delivery updateStatus(@PathVariable Long id, @RequestBody DeliveryStatusRequest request){
        return deliveryService.updateDeliveryStatus(id,request.getStatus());
    }


}
