package org.example.simplecrud.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @NotBlank(message = "name can't be blank")
    private String stu_name;

    @NotNull(message = "Age is required")
    @Min(value = 6, message = "Minimum age is 6")
    @Max(value = 20, message = "Maximum age is 20")
    private Integer stu_age;
    private Boolean isActive;

    @NotNull(message = "Student ID is required")
    @Column(unique = true, nullable = false)
    @Positive(message = "Student ID must be positive")
    private Integer stu_id;
    private LocalDate localDate = LocalDate.now();

    public Student(String stu_name,Integer  stu_age, Boolean isActive,Integer stu_id){
        this.stu_name = stu_name;
        this.stu_age = stu_age;
        this.isActive = isActive;
        this.stu_id = stu_id;
    }

}
