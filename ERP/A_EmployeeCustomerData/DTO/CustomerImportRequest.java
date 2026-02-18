package com.example.ERP.A_EmployeeCustomerData.DTO;

import lombok.Data;

import java.util.List;
@Data
public class CustomerImportRequest {
    private List<CustomerDTO> customers;
}
