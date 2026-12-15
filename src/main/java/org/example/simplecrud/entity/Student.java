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
    @Column(name = "stu_name")
    private String stuName;

    @NotNull(message = "Age is required")
    @Min(value = 6, message = "Minimum age is 6")
    @Max(value = 20, message = "Maximum age is 20")
    @Column(name = "stu_age")
    private Integer stuAge;
    private Boolean isActive;

    @NotNull(message = "Student ID is required")
    @Column(name = "stu_id", unique = true, nullable = false)
    @Positive(message = "Student ID must be positive")
    private Integer stuId;
    private LocalDate localDate = LocalDate.now();

    public Student(String stuName, Integer stuAge, Boolean isActive, Integer stuId) {
        this.stuName = stuName;
        this.stuAge = stuAge;
        this.isActive = isActive;
        this.stuId = stuId;
    }

}
