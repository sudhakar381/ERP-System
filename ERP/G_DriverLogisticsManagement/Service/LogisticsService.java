package com.example.ERP.G_DriverLogisticsManagement.Service;

import com.example.ERP.G_DriverLogisticsManagement.Model.DeliveryAssingnment;
import com.example.ERP.G_DriverLogisticsManagement.Model.DeliveryStatus;
import com.example.ERP.G_DriverLogisticsManagement.Model.Driver;
import com.example.ERP.G_DriverLogisticsManagement.Repository.DeliveryAssingmentRepository;
import com.example.ERP.G_DriverLogisticsManagement.Repository.DriverRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

@Service
@Data
@AllArgsConstructor
public class LogisticsService {
    private final DriverRepository driverRepo;
    private final DeliveryAssingmentRepository assignmentRepo;


    @Transactional
    public DeliveryAssingnment assignDriver(Long orderId) {
        Driver driver = driverRepo.findFirstByAvailableTrue()
                .orElseThrow(() -> new RuntimeException("No drivers available"));


        driver.setAvailable(false);


        DeliveryAssingnment assignment = new DeliveryAssingnment();
       // assignment.setOrderId(orderId);
        assignment.setDriver(driver);
        assignment.setStatus(DeliveryStatus.ASSIGNED);


        return assignmentRepo.save(assignment);
    }

    @Transactional
    public DeliveryAssingnment updateStatus(Long orderId, DeliveryStatus status) {
        DeliveryAssingnment assignment = assignmentRepo.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));


        assignment.setStatus(status);


        if (status == DeliveryStatus.DELIVERED) {
            Driver driver = assignment.getDriver();
            driver.setAvailable(true);
            driverRepo.save(driver);
        }


        return assignmentRepo.save(assignment);
    }
}
