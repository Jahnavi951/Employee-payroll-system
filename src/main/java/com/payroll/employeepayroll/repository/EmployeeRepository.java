package com.payroll.employeepayroll.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.payroll.employeepayroll.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmployeeId(String employeeId);

}