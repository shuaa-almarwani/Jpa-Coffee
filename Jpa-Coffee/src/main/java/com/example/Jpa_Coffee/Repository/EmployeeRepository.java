package com.example.Jpa_Coffee.Repository;

import com.example.Jpa_Coffee.Model.Coffee;
import com.example.Jpa_Coffee.Model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    Employee findEmployeeById(Integer id);
}
