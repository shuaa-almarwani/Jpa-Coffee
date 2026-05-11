package com.example.Jpa_Coffee.Service;

import com.example.Jpa_Coffee.Api.ApiException;
import com.example.Jpa_Coffee.Model.Coffee;
import com.example.Jpa_Coffee.Model.Employee;
import com.example.Jpa_Coffee.Repository.CoffeeRepository;
import com.example.Jpa_Coffee.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CoffeeService {


    private final CoffeeRepository coffeeRepository;
    private final EmployeeRepository employeeRepository;


    public List<Coffee> getAllCoffee() {
        return coffeeRepository.findAll();
    }
//
//    public void addCoffee(Coffee coffee) {
//        List<Employee> employees = employeeService.getAllEmployee();
//        for (Employee e : employees){
//           if (!Objects.equals(coffee.getEmployeeId(), e.getId())){
//               throw new ApiException("Employee not found");
//           }
//            coffeeRepository.save(coffee);
//        }
//
//    }
    public void addCoffee(Coffee coffee) {
       if(employeeRepository.findById(coffee.getEmployeeId()).isEmpty()){
          throw  new ApiException("Employee not found");
       }
        coffeeRepository.save(coffee);
    }

    public void updateCoffee(Integer id, Coffee coffee) {
        Coffee oldCoffee = coffeeRepository.giveMyById(id);
        if (oldCoffee == null) {
            throw new ApiException("coffee not found");
        }
        oldCoffee.setName(coffee.getName());
        oldCoffee.setPrice(coffee.getPrice());
        oldCoffee.setCategory(coffee.getCategory());
        coffeeRepository.save(oldCoffee);
    }


    public void deleteCoffee(Integer id) {
        Coffee oldCoffee = coffeeRepository.getById(id);
        if (oldCoffee == null) {
            throw new ApiException("coffee not found");
        }
        coffeeRepository.delete(oldCoffee);
    }

    public List<Coffee> getCoffeeByCategory(String category) {

        List<Coffee> coffeeList = coffeeRepository.findCoffeeByCategory(category);
        if (coffeeList.isEmpty()) {
            throw new ApiException("not found Coffee");
        }

        return coffeeList;
    }

    public List<Coffee> findCoffeesByEmployeeId(Integer id){
        List<Coffee> coffeeList = coffeeRepository.findCoffeesByEmployeeId(id);
        if(coffeeList.isEmpty()){
            throw new ApiException("not found Coffee");
        }
        return coffeeList;
    }

    public List<Coffee> giveCoffeeBasedPrice(Integer min, Integer max){
        List<Coffee> coffeeList = coffeeRepository.giveCoffeeBasedPrice(min,max);
        if (coffeeList.isEmpty()) {
            throw new ApiException("not found Coffee");
        }

        return coffeeList;
    }

}
