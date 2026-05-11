package com.example.Jpa_Coffee.Service;

import com.example.Jpa_Coffee.Api.ApiException;
import com.example.Jpa_Coffee.Model.Employee;
import com.example.Jpa_Coffee.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    public void addEmployee(Employee employee) {
        employeeRepository.save(employee);
    }

    public void updateEmployee(Integer id, Employee employee) {
        Employee oldEmployee = employeeRepository.findEmployeeById(id);
        if (oldEmployee == null) {
            throw new ApiException("Employee");
        }
        oldEmployee.setName(employee.getName());
        employeeRepository.save(oldEmployee);
    }

    public void deleteEmployee(Integer id) {
        Employee oldEmployee = employeeRepository.findEmployeeById(id);
        if (oldEmployee == null) {
            throw new ApiException("Employee");
        }

        employeeRepository.delete(oldEmployee);
    }

}
