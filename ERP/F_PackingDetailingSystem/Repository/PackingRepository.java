package com.example.ERP.F_PackingDetailingSystem.Repository;

import com.example.ERP.F_PackingDetailingSystem.Model.Packing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PackingRepository extends JpaRepository<Packing,Long> {

    List<Packing> findByStatus(String status);

    List<Packing> findByOrder_Id(Long orderId);
}
