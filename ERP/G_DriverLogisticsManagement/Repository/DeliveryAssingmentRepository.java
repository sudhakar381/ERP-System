package com.example.ERP.G_DriverLogisticsManagement.Repository;

import com.example.ERP.G_DriverLogisticsManagement.Model.DeliveryAssingnment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DeliveryAssingmentRepository extends JpaRepository<DeliveryAssingnment,Long> {

    Optional<DeliveryAssingnment> findByOrderId(Long orderId);
}
