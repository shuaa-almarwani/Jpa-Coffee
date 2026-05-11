package com.example.Jpa_Coffee.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Coffee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "name should not be empty")
    @Size(min = 3, message = "name have to be more than 3 characters")
    @Column(columnDefinition = "varchar(15) not null")
    private String name;
    @NotNull(message = "price should not be empty")
    @PositiveOrZero
    @Column(columnDefinition = "int not null")
    private Integer price;
    @NotEmpty(message = "category should not be empty")
    @Pattern(regexp = "(?i)^(sweet|drink)$", message = "category have to be 'Sweet' or 'Drink' only")
    @Column(columnDefinition = "VARCHAR(5) CHECK (category IN ('sweet', 'drink'))")
    private String category;
    @Column(columnDefinition = "int not null")
    private Integer employeeId ;
}
