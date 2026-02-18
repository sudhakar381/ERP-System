package com.example.ERP.G_DriverLogisticsManagement.Controller;

import com.example.ERP.G_DriverLogisticsManagement.DTO.AssignDriverRequest;
import com.example.ERP.G_DriverLogisticsManagement.DTO.DeliveryStatusUpdateRequest;
import com.example.ERP.G_DriverLogisticsManagement.Model.DeliveryAssingnment;
import com.example.ERP.G_DriverLogisticsManagement.Service.LogisticsService;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/logistics")
public class LogisticsController {
    private final LogisticsService service;

//    @PostMapping("/assign")
//    public DeliveryAssingment assignDriver(@RequestBody AssignDriverRequest req) {
//        return service.assignDriver(req.getOrderId());
//    }
//    @PutMapping("/status/{orderId}")
//    public DeliveryAssignment updateStatus(
//            @PathVariable Long orderId,
//            @RequestBody DeliveryStatusUpdateRequest req) {
//        return service.updateStatus(orderId, req.getStatus());
//    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping("/assign")
    public DeliveryAssingnment assignDriver(@RequestBody AssignDriverRequest req){
        return service.assignDriver(req.getOrderId());
    }
    @PreAuthorize("hasAnyRole('ADMIN','WAREHOUSE')")
    @PutMapping("status/{orderId}")
    public DeliveryAssingnment updateStatus(
            @PathVariable Long orderId,
            @RequestBody DeliveryStatusUpdateRequest req){
        return service.updateStatus(orderId,req.getStatus());
    }

}
