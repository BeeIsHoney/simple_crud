package org.example.simplecrud.controller;

import lombok.RequiredArgsConstructor;
import org.example.simplecrud.entity.Student;
import org.example.simplecrud.exception.StudentIdAlreadyExistException;
import org.example.simplecrud.service.StudentService;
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
    public ResponseEntity<Student> getStudentById(@PathVariable("stu_id") Long id){
        Student stu = studentService.findStudentById(id);
        return ResponseEntity.ok(stu);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudents(){
        List<Student> students = studentService.findAllStudent();
        return ResponseEntity.ok(students);
    }
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){

        for (Student s : studentService.findAllStudent()){
            if(student.getStu_id().equals(s.getStu_id())){
                throw new StudentIdAlreadyExistException("this  student id already exist");
            }
        }
        Student create = studentService.createStudent(student);
        return  ResponseEntity.status(HttpStatus.CREATED).body(create);
    }

    @PatchMapping("/edit/{stu_id}")
    public ResponseEntity<Student> editStudent(@PathVariable("stu_id") Long id, @RequestBody Student student){
        Student existStudent = studentService.editStudent(id,student);
        return  ResponseEntity.status(HttpStatus.OK).body(existStudent);
    }

    @DeleteMapping("/delete/{stu_id}")
    public  ResponseEntity<Void>   deleteStudent(@PathVariable("stu_id") Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
