package com.elearning.employeecrud.controller;


import com.elearning.employeecrud.entity.Employee;
import com.elearning.employeecrud.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> GetAllEmployee() {
        return employeeService.getAllEmployee();
    }
    @GetMapping("/{id}")
    public Optional<Employee> GetEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    @PostMapping("/add")
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.AddEmployee(employee);
    }
    @PutMapping("update/{id}")
    public Employee UpdateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        return employeeService.UpdateEmployee(id, employee);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        employeeService.DeleteEmployee(id);
    }

}
