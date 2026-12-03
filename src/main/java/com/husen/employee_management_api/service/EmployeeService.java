package com.husen.employee_management_api.service;

import com.husen.employee_management_api.dto.EmployeeRequest;
import com.husen.employee_management_api.dto.EmployeeResponse;
import com.husen.employee_management_api.model.Employee;

import java.util.List;

public interface EmployeeService {

    List<EmployeeResponse> getAllEmployees();

    EmployeeResponse createEmployee(EmployeeRequest employee);

    EmployeeResponse getEmployeeById(Long id);

    EmployeeResponse updateEmployee(Long employeeId, EmployeeRequest employeeRequest);

    void deleteEmployee(Long id);

}
