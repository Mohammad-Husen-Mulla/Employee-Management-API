package com.husen.employee_management_api.service;

import com.husen.employee_management_api.dto.EmployeeRequest;
import com.husen.employee_management_api.dto.EmployeeResponse;
import com.husen.employee_management_api.exception.EmployeeNotFoundException;
import com.husen.employee_management_api.exception.InvalidMethodParameterException;
import com.husen.employee_management_api.model.Employee;
import com.husen.employee_management_api.repository.EmployeeRepository;
import com.husen.employee_management_api.util.AppConstants;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository employeeRepository;

    private static final Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);


    @Autowired
    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<EmployeeResponse> getAllEmployees() {

        List<Employee> employees = employeeRepository.findAll();

        if(employees.isEmpty()) {
            logger.info(AppConstants.EMPLOYEE_EMPTY_LIST_MSG);
            return List.of();
        }

        return employees.stream()
                .map(this::mapToEmployeeResponse).toList();
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest employeeRequest) {

        if(employeeRequest==null){
            logger.info(AppConstants.INVALID_EMPLOYEE_OBJECT_MSG);
            throw new RuntimeException();
        }

        Employee employee = getEmployee(employeeRequest);

        Employee savedEmployee = employeeRepository.save(employee);

        return mapToEmployeeResponse(savedEmployee);

    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) {

        if(id == null || id == 0) {
            throw new InvalidMethodParameterException(AppConstants.INVALID_EMPLOYEE_ID_MSG);
        }

        Employee employee = findEmployeeById(id);

        return mapToEmployeeResponse(employee);
    }

    @Override
    public EmployeeResponse updateEmployee(Long employeeId, EmployeeRequest employeeRequest) {

        if(employeeId == null || employeeId == 0) {
            throw new InvalidMethodParameterException(AppConstants.INVALID_EMPLOYEE_ID_MSG);
        }

        if(employeeRequest == null) {
            throw new InvalidMethodParameterException(AppConstants.INVALID_EMPLOYEE_OBJECT_MSG);
        }

        Employee employee = findEmployeeById(employeeId);

        employee.setName(employeeRequest.getName());
        employee.setSalary(employeeRequest.getSalary());
        employee.setDepartment(employeeRequest.getDepartment());

        Employee savedEmployee = employeeRepository.save(employee);

        return mapToEmployeeResponse(savedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    private Employee findEmployeeById(Long id){

        if(id == null || id == 0) {
            throw new InvalidMethodParameterException(AppConstants.INVALID_EMPLOYEE_ID_MSG);
        }
        return employeeRepository.findById(id)
                .orElseThrow(() ->new EmployeeNotFoundException(AppConstants.EMPLOYEE_NOT_FOUND_MSG));
    }

    private EmployeeResponse mapToEmployeeResponse(Employee employee){
        EmployeeResponse employeeResponse = new EmployeeResponse();
        employeeResponse.setId(employee.getId());
        employeeResponse.setName(employee.getName());
        employeeResponse.setDepartment(employee.getDepartment());
        employeeResponse.setSalary(employee.getSalary());
        return employeeResponse;
    }

    private static @NonNull Employee getEmployee(EmployeeRequest employeeRequest) {
        Employee employee = new Employee();
        employee.setName(employeeRequest.getName());
        employee.setDepartment(employeeRequest.getDepartment());
        employee.setSalary(employeeRequest.getSalary());
        return employee;
    }
}
