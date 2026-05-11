package com.example.Jpa_Coffee.Repository;

import com.example.Jpa_Coffee.Model.Coffee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CoffeeRepository extends JpaRepository<Coffee,Integer> {

    Coffee findCoffeeById(Integer id);
    @Query("select c from Coffee c where c.id=?1")
    Coffee giveMyById(Integer is);
    List<Coffee> findCoffeeByCategory(String category);

    @Query("select c from Coffee c where c.price>=?1 AND c.price<=?2 ")
    List<Coffee> giveCoffeeBasedPrice( Integer min, Integer max);

    List<Coffee> findCoffeesByEmployeeId(Integer employeeId);

}
