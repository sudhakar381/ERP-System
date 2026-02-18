package com.example.ERP.A_EmployeeCustomerData.Repository;

import com.example.ERP.A_EmployeeCustomerData.Model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
