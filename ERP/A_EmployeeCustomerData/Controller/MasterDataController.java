package com.example.ERP.A_EmployeeCustomerData.Controller;

import com.example.ERP.A_EmployeeCustomerData.DTO.CustomerImportRequest;
import com.example.ERP.A_EmployeeCustomerData.DTO.EmployeeImportRequest;
import com.example.ERP.A_EmployeeCustomerData.Model.Customer;
import com.example.ERP.A_EmployeeCustomerData.Model.Employee;
import com.example.ERP.A_EmployeeCustomerData.Service.MasterDataService;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/master")
public class MasterDataController {
    private final MasterDataService service;

    // EMPLOYEE
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/import/employees")
    public String importEmployees(
            @RequestBody EmployeeImportRequest request) {
        service.importEmployees(request.getEmployees());
        return "Employee data imported successfully";
    }


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/export/employees")
    public List<Employee> exportEmployees() {
        return service.exportEmployees();
    }

    // CUSTOMER
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/import/customers")
    public String importCustomers(
            @RequestBody CustomerImportRequest request) {
        service.importCustomers(request.getCustomers());
        return "Customer data imported successfully";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/export/customers")
    public List<Customer> exportCustomers() {
        return service.exportCustomers();
    }
}
