package com.ritesh.service.Impl;

import com.ritesh.dto.EmployeeDto;
import com.ritesh.entity.Employee;
import com.ritesh.repository.EmployeeRepository;
import com.ritesh.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    @Override
    public List<EmployeeDto> getAllEmployee() {
        List<Employee> employees = employeeRepository.findAll();
        return employees
                .stream()
                .map(employee -> new EmployeeDto(employee.getId(), employee.getUsername(), employee.getDesignation()))
                .toList();
    }
}
