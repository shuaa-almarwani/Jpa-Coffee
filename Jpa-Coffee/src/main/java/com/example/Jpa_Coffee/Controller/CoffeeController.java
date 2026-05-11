package com.example.Jpa_Coffee.Controller;

import com.example.Jpa_Coffee.Api.ApiResponse;
import com.example.Jpa_Coffee.Model.Coffee;
import com.example.Jpa_Coffee.Service.CoffeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/coffee")
@RequiredArgsConstructor
public class CoffeeController {

    private final CoffeeService coffeeService;


    @GetMapping("/get")
    public ResponseEntity<?> getAllCoffee(){
        return ResponseEntity.status(200).body(coffeeService.getAllCoffee());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCoffee(@RequestBody @Valid Coffee coffee, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        coffeeService.addCoffee(coffee);
        return ResponseEntity.status(201).body(new ApiResponse("coffee added successfully "));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCoffee (@PathVariable Integer id ,@RequestBody @Valid Coffee coffee, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        coffeeService.updateCoffee(id,coffee);
        return ResponseEntity.status(200).body(new ApiResponse("coffee updated successfully"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCoffee (@PathVariable Integer id ){
        coffeeService.deleteCoffee(id);
        return ResponseEntity.status(200).body(new ApiResponse("coffee deleted successfully "));

    }

    @GetMapping("category/{category}")
    public ResponseEntity<?> getCoffeeByCategory(@PathVariable String category){
        return ResponseEntity.status(200).body(coffeeService.getCoffeeByCategory(category));

    }

    @GetMapping("coffee-by-employee-id/{id}")
    public ResponseEntity<?> findCoffeesByEmployeeId(@PathVariable Integer id){
        return ResponseEntity.status(200).body(coffeeService.findCoffeesByEmployeeId(id));

    }


    @GetMapping("coffee-based-price/{min}/{max}")
    public ResponseEntity<?> giveCoffeeBasedPrice(@PathVariable Integer min, @PathVariable Integer max){
        return ResponseEntity.status(200).body(coffeeService.giveCoffeeBasedPrice(min,max));

    }

}
