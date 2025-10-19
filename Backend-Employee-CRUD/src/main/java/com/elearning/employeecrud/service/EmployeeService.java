package com.elearning.employeecrud.service;

import com.elearning.employeecrud.entity.Employee;
import com.elearning.employeecrud.repo.EmployeeRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepo employeeRepo;

    public EmployeeService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    public List<Employee> getAllEmployee() {
        return employeeRepo.findAll()
                .stream()
                .map(emp -> new Employee(emp.getId(), emp.getFirstName(), emp.getLastName(), emp.getEmail()))
                .collect(Collectors.toList());
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepo.findById(id);
    }

    public Employee AddEmployee(Employee E) {
        return employeeRepo.save(E);
    }

    public Employee UpdateEmployee(Long id, Employee updatedEmployee) {
        return employeeRepo.findById(id)
                .map(Employee -> {
                    Employee.setFirstName(updatedEmployee.getFirstName());
                    Employee.setLastName(updatedEmployee.getLastName());
                    Employee.setEmail(updatedEmployee.getEmail());
                    return employeeRepo.save(Employee);
                })
                .orElseThrow(()-> new RuntimeException("client not found"));
    }

    public void DeleteEmployee(Long id) {
        if (!employeeRepo.existsById(id)) {
            throw new RuntimeException("Employee not found");
        }
        employeeRepo.deleteById(id);
    }
}

