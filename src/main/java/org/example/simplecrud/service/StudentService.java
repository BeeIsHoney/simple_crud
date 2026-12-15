package org.example.simplecrud.service;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.simplecrud.dao.StudentDao;
import org.example.simplecrud.entity.Student;
import org.example.simplecrud.exception.StudentNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentDao studentDao;

    public Student createStudent(Student student){
        return studentDao.save(student);
    }

    public Student findStudentById(Long id){
        return studentDao.findById(id).orElseThrow(() -> new StudentNotFoundException("Can't find student"));
    }

    public List<Student> findAllStudent(){
        return studentDao.findAll();
    }

    public Student editStudent(Long id,Student student){

        Student existStu = findStudentById(id);

        if(student.getStu_name() != null){
            existStu.setStu_name(student.getStu_name());
        }
        if(student.getStu_age() != null){
            existStu.setStu_age(student.getStu_age());
        }
        if(student.getIsActive() != null){
            existStu.setIsActive(student.getIsActive());
        }
        if(student.getStu_id() != null){
            existStu.setStu_id(student.getStu_id());
        }

        return  studentDao.save(existStu);
    }

    public void deleteStudent(Long id){
        Student del = findStudentById(id);
        studentDao.delete(del);
    }
}
