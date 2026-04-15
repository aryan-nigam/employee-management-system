package com.example.employeemanagement.service;
import com.example.employeemanagement.dto.EmployeeRequestDto;
import com.example.employeemanagement.dto.EmployeeResponseDto;
import java.util.List;
public interface EmployeeService {
    EmployeeResponseDto createEmployee(EmployeeRequestDto  employeeRequestDto);
    List<EmployeeResponseDto> getAllEmployees();
    EmployeeResponseDto getEmployeeById(Long id);
    EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto);
    void deleteEmployee(Long id);
}
