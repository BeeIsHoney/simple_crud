package org.example.simplecrud.dao;

import org.example.simplecrud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentDao extends JpaRepository<Student,Long> {

    @Query("""
    SELECT COUNT(s) FROM Student s Where s.stu_id = :studentId
""")
    long countByStudentId(@Param("studentId") Integer id);

    @Query("""
    Select s From Student s 
    Where lower(s.stu_name)
    like lower(concat('%',:name,'%') ) 
""")
    List<Student> searchByName(@Param("name") String name);

    @Query("""
    Select s From Student s 
    Where(:age is null or s.stu_age = :age)
    and (:active is null or s.isActive = :active)
""")
    List<Student> searchByAgendActive(@Param("age") Integer age ,@Param("active")Boolean active );
}





