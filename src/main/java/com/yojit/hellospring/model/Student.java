package com.yojit.hellospring.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Name cannot be blank")
    @Size(min = 3,max = 30)
    private String name;

    @Min(1)
    private int age;

    @NotBlank
    private String city;

    @OneToMany(mappedBy = "student",
            cascade = CascadeType.ALL)

    @JsonManagedReference
    private List<Laptop> laptops;

}