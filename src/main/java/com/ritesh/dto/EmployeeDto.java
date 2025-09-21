package com.ritesh.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class EmployeeDto {
    private String id;
    private String username;
    private String designation;
}
