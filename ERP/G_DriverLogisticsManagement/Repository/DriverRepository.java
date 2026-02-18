package com.example.ERP.G_DriverLogisticsManagement.Repository;

import com.example.ERP.G_DriverLogisticsManagement.Model.Driver;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver,Long> {
//    @Lock(LockModeType.PESSIMISTIC_WRITE)
//    @Query("SELECT d FROM Driver d WHERE d.available = 'AVAILABLE'")


    Optional<Driver> findFirstByAvailableTrue();
}
