package org.example.simplecrud.mapper;

import org.example.simplecrud.dto.GetStudentResponse;
import org.example.simplecrud.entity.Student;

public class StudentMapper {

    public static GetStudentResponse response(Student student){
        return new GetStudentResponse(
                student.getStu_name(),
                student.getStu_age(),
                student.getIsActive(),
                student.getStu_id()
        );
    }
}
