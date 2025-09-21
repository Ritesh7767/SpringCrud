package com.ritesh.service;

import com.ritesh.dto.EmployeeDto;
import com.ritesh.entity.Employee;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface EmployeeService {
    List<EmployeeDto> getAllEmployee();
}
