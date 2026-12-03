package com.husen.employee_management_api.service;

import com.husen.employee_management_api.dto.EmployeeRequest;
import com.husen.employee_management_api.dto.EmployeeResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    public EmployeeServiceImpl() {
        super();
    }

    @Override
    public List<EmployeeResponse> getAllEmployees() {
        return List.of();
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest employee) {
        return null;
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) {
        return null;
    }

    @Override
    public EmployeeResponse updateEmployee(Long employeeId, EmployeeRequest employeeRequest) {
        return null;
    }

    @Override
    public void deleteEmployee(Long id) {

    }
}
