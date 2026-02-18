package com.example.ERP.A_EmployeeCustomerData.Service;

import com.example.ERP.A_EmployeeCustomerData.DTO.CustomerDTO;
import com.example.ERP.A_EmployeeCustomerData.DTO.EmployeeDTO;
import com.example.ERP.A_EmployeeCustomerData.Model.Customer;
import com.example.ERP.A_EmployeeCustomerData.Model.Employee;
import com.example.ERP.A_EmployeeCustomerData.Repository.CustomerRepository;
import com.example.ERP.A_EmployeeCustomerData.Repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class MasterDataService {
    private final EmployeeRepository employeeRepo;
    private final CustomerRepository customerRepo;

    @Transactional
    public void importEmployees(List<EmployeeDTO> employees) {
        for (EmployeeDTO dto : employees) {
            Employee e = new Employee();
            e.setEmployeeCode(dto.employeeCode);
            e.setName(dto.name);
            e.setEmail(dto.email);
            e.setPhone(dto.phone);
            e.setDepartment(dto.department);
            e.setDesignation(dto.designation);
            employeeRepo.save(e);
        }
}


    @Transactional
    public void importCustomers(List<CustomerDTO> customers) {
        for (CustomerDTO dto : customers) {
            Customer c = new Customer();
            c.setCustomerCode(dto.customerCode);
            c.setName(dto.name);
            c.setEmail(dto.email);
            c.setPhone(dto.phone);
            c.setAddress(dto.address);
            c.setCustomerType(dto.customerType);
            customerRepo.save(c);
        }
    }

    public List<Employee> exportEmployees() {
        return employeeRepo.findAll();
    }

    public List<Customer> exportCustomers() {
        return customerRepo.findAll();
    }

}
