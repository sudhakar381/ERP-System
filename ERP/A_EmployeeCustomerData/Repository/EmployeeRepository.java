package com.example.ERP.A_EmployeeCustomerData.Repository;

import com.example.ERP.A_EmployeeCustomerData.Model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
}
