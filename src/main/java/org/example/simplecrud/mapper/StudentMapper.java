package org.example.simplecrud.mapper;

import org.example.simplecrud.dto.GetStudentResponse;
import org.example.simplecrud.entity.Student;

import java.util.List;

public class StudentMapper {

    public static GetStudentResponse response(Student student){
        return new GetStudentResponse(
                student.getStuName(),
                student.getStuAge(),
                student.getIsActive(),
                student.getStuId()
        );
    }

    public static List<GetStudentResponse> responseList(List<Student> students){
        return students.stream()
                .map(StudentMapper::response)
                .toList();
    }
}
