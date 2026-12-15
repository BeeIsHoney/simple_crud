package org.example.simplecrud.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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

    private String stu_name;
    private Integer stu_age;
    private Boolean isActive;
    private Integer stu_id;
    private LocalDate localDate = LocalDate.now();

    public Student(String stu_name,Integer  stu_age, Boolean isActive,Integer stu_id){
        this.stu_name = stu_name;
        this.stu_age = stu_age;
        this.isActive = isActive;
        this.stu_id = stu_id;
    }

}
