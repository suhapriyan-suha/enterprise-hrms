package com.hrms.employee.service.impl;

import com.hrms.employee.repository.EmployeeRepository;
import com.hrms.employee.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

}