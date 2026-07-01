package com.hrms.employee.repository;

import com.hrms.employee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    /**
     * Check whether an employee with the given employee ID already exists.
     */
    boolean existsByEmployeeId(String employeeId);

    /**
     * Check whether an employee with the given email already exists.
     */
    boolean existsByEmail(String email);

    /**
     * Check whether an employee with the given phone number already exists.
     */
    boolean existsByPhoneNumber(String phoneNumber);

    /**
     * Find an employee by business employee ID.
     */
    Optional<Employee> findByEmployeeId(String employeeId);

    /**
     * Find an employee by email.
     */
    Optional<Employee> findByEmail(String email);
}