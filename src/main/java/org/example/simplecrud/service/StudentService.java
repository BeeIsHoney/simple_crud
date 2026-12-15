package org.example.simplecrud.service;

import lombok.RequiredArgsConstructor;
import org.example.simplecrud.dao.StudentDao;
import org.example.simplecrud.dto.CreateStudentRequest;
import org.example.simplecrud.dto.GetStudentResponse;
import org.example.simplecrud.dto.UpdateStudentRequest;
import org.example.simplecrud.entity.Student;
import org.example.simplecrud.exception.StudentIdAlreadyExistException;
import org.example.simplecrud.exception.StudentNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentDao studentDao;

    public Student createStudent(CreateStudentRequest c){
            if(studentDao.countByStudentId(c.stu_id()) > 0 ){
                throw new StudentIdAlreadyExistException("this  student id already exist");
            }
        // Manual Mapping
        Student stu = new Student(c.stu_name(),c.stu_age(),c.isActive(),c.stu_id());

        return studentDao.save(stu);
    }

    public Page<Student> findAllStudents(
            int page, int size, String sortBy, String direction) {

        // Support existing API sort names as well as Java entity property names.
        String property = switch (sortBy) {
            case "stu_name" -> "stuName";
            case "stu_age" -> "stuAge";
            case "stu_id" -> "stuId";
            case "is_active" -> "isActive";
            case "local_date" -> "localDate";
            default -> sortBy;
        };

        Sort sort = Sort.by(
                Sort.Direction.fromString(direction),
                property
        );

        Pageable pageable = PageRequest.of(page, size, sort);

        return studentDao.findAll(pageable);
    }

    public List<Student> searchByName(String name){
        return studentDao.searchByName(name);
    }

    public List<Student> searchByAgeAndActive(Integer age,Boolean active){
        return  studentDao.searchByAgendActive(age,active);
    }

    public Student findStudentById(Long id){
        return studentDao.findById(id).orElseThrow(() -> new StudentNotFoundException("Can't find student"));
    }

    public List<Student> findAllStudent(){
        return studentDao.findAll();
    }

    public Student editStudent(Long id, UpdateStudentRequest student){

        Student existStu = findStudentById(id);

        if(student.stu_name() != null){
            existStu.setStuName(student.stu_name());
        }
        if(student.stu_age() != null){
            existStu.setStuAge(student.stu_age());
        }
        if(student.isActive() != null){
            existStu.setIsActive(student.isActive());
        }
        if(student.stu_id() != null){
            existStu.setStuId(student.stu_id());
        }

        return  studentDao.save(existStu);
    }

    public void deleteStudent(Long id){
        Student del = findStudentById(id);
        studentDao.delete(del);
    }


}
