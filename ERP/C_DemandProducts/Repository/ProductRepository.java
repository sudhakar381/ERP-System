package com.example.ERP.C_DemandProducts.Repository;

import com.example.ERP.C_DemandProducts.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {

}
