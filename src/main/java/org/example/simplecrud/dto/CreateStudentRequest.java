package org.example.simplecrud.dto;

public record CreateStudentRequest(String stu_name, Integer stu_age, Integer stu_id, Boolean isActive){
}
