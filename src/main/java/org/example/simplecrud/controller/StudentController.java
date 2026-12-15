package org.example.simplecrud.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.simplecrud.dto.CreateStudentRequest;
import org.example.simplecrud.dto.GetStudentResponse;
import org.example.simplecrud.dto.UpdateStudentRequest;
import org.example.simplecrud.entity.Student;
import org.example.simplecrud.exception.StudentIdAlreadyExistException;
import org.example.simplecrud.mapper.StudentMapper;
import org.example.simplecrud.service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/{stu_id}")
    public ResponseEntity<GetStudentResponse> getStudentById(@PathVariable("stu_id") Long id){
        Student stu = studentService.findStudentById(id);
        GetStudentResponse stuMap = StudentMapper.response(stu);
        return ResponseEntity.ok(stuMap);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<GetStudentResponse>> getAllStudents(){
        List<Student> students = studentService.findAllStudent();
        List<GetStudentResponse> studentResponseList = StudentMapper.responseList(students);
        return ResponseEntity.ok(studentResponseList);
    }
    @PostMapping("/create")
    public ResponseEntity<GetStudentResponse> createStudent(@Valid @RequestBody CreateStudentRequest c){

        Student create = studentService.createStudent(c);
        GetStudentResponse stu =  StudentMapper.response(create);
        return  ResponseEntity.status(HttpStatus.CREATED).body(stu);
    }

    @PatchMapping("/edit/{stu_id}")
    public ResponseEntity<GetStudentResponse> editStudent(@PathVariable("stu_id") Long id, @RequestBody UpdateStudentRequest student){
        Student existStudent = studentService.editStudent(id,student);
        GetStudentResponse stuMap = StudentMapper.response(existStudent);
        return  ResponseEntity.status(HttpStatus.OK).body(stuMap);
    }

    @DeleteMapping("/delete/{stu_id}")
    public  ResponseEntity<Void>   deleteStudent(@PathVariable("stu_id") Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<GetStudentResponse>> searchByName(@RequestParam("name") String name){

        List<GetStudentResponse> getStudentResponses = StudentMapper.responseList(studentService.searchByName(name));

        return ResponseEntity.status(HttpStatus.FOUND).body(getStudentResponses);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<GetStudentResponse>> searchByAgeAndActive(@RequestParam(required = false) Integer age,@RequestParam(required = false) Boolean isActive){

        List<GetStudentResponse> getStudentResponses = StudentMapper.responseList(studentService.searchByAgeAndActive(age,isActive));

        return ResponseEntity.status(HttpStatus.FOUND).body(getStudentResponses);
    }

    @GetMapping("/page")
    public ResponseEntity<Page<GetStudentResponse>> getStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ){

      Page<Student> students = studentService.findAllStudents(page, size,sortBy,direction);

      return ResponseEntity.ok(
              students.map(StudentMapper::response)
      );

    }
}
