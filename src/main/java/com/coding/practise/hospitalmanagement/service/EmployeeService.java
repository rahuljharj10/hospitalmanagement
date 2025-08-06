package com.coding.practise.hospitalmanagement.service;

import com.coding.practise.hospitalmanagement.entity.Employee;
import com.coding.practise.hospitalmanagement.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployees() {

        return employeeRepository.findAll();
    }
}
