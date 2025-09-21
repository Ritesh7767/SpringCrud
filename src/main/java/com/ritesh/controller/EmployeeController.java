package com.ritesh.controller;

import com.ritesh.dto.EmployeeDto;
import com.ritesh.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping("/employees")
    public List<EmployeeDto> getAllEmployees(){
        return employeeService.getAllEmployee();
    }
}
