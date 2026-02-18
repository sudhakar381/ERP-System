package com.example.ERP.C_DemandProducts.Repository;

import com.example.ERP.C_DemandProducts.Model.Orderitem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Orderitem,Long> {

}
