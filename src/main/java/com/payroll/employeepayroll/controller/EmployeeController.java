package com.payroll.employeepayroll.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payroll.employeepayroll.model.Employee;
import com.payroll.employeepayroll.repository.EmployeeRepository;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class EmployeeController {

    @Autowired
    private EmployeeRepository repository;

    // ==============================
    // ADD EMPLOYEE (ADMIN)
    // ==============================
    @PostMapping("/employees")
    public ResponseEntity<?> addEmployee(@RequestBody Employee employee) {

        if (repository.findByEmployeeId(employee.getEmployeeId()).isPresent()) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Employee ID already exists");
        }

        repository.save(employee);
        return ResponseEntity.ok("Employee Added Successfully");
    }

    // ==============================
    // GET ALL EMPLOYEES
    // ==============================
    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // ==============================
    // GET EMPLOYEE BY employeeId
    // ==============================
    @GetMapping("/employees/{employeeId}")
    public ResponseEntity<?> getEmployee(@PathVariable String employeeId) {

        Optional<Employee> emp = repository.findByEmployeeId(employeeId);

        if (emp.isPresent()) {
            return ResponseEntity.ok(emp.get());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Employee Not Found");
    }

    // ==============================
    // UPDATE EMPLOYEE SALARY ONLY
    // ==============================
    @PutMapping("/employees/{employeeId}")
    public ResponseEntity<?> updateEmployee(
            @PathVariable String employeeId,
            @RequestBody Employee newEmployee) {

        Optional<Employee> emp = repository.findByEmployeeId(employeeId);

        if (emp.isPresent()) {

            Employee existing = emp.get();

            existing.setBasic(newEmployee.getBasic());
            existing.setHra(newEmployee.getHra());
            existing.setDa(newEmployee.getDa());
            existing.setDeductions(newEmployee.getDeductions());

            repository.save(existing);

            return ResponseEntity.ok("Salary Updated Successfully");
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Employee Not Found");
    }

    // ==============================
    // DELETE EMPLOYEE
    // ==============================
    @DeleteMapping("/employees/{employeeId}")
    public ResponseEntity<?> deleteEmployee(@PathVariable String employeeId) {

        Optional<Employee> emp = repository.findByEmployeeId(employeeId);

        if (emp.isPresent()) {
            repository.delete(emp.get());
            return ResponseEntity.ok("Employee Deleted Successfully");
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Employee Not Found");
    }

    // ==============================
    // LOGIN (ADMIN & EMPLOYEE)
    // ==============================
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Employee loginRequest) {

        Optional<Employee> emp =
                repository.findByEmployeeId(loginRequest.getEmployeeId());

        if (emp.isPresent() &&
                emp.get().getPassword().equals(loginRequest.getPassword())) {

            return ResponseEntity.ok(emp.get());
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Invalid Credentials");
    }
}