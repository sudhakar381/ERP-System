package com.example.ERP.A_EmployeeCustomerData.DTO;

import lombok.Data;

import java.util.List;
@Data
public class EmployeeImportRequest {
    private List<EmployeeDTO> employees;
}
