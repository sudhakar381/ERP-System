package com.example.ERP.H_Delivery.Repository;


import com.example.ERP.H_Delivery.Model.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
@Repository
public interface DeliveryRepository extends JpaRepository<Delivery,Long> {
    List<Delivery> findBydeliverydateBetween(LocalDate fromDate, LocalDate toDate);
}
