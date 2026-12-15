package org.example.simplecrud.dao;

import org.example.simplecrud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentDao extends JpaRepository<Student,Long> {

    @Query("""
    SELECT COUNT(s) FROM Student s Where s.stu_id = :studentId
""")
    long countByStudentId(@Param("studentId") Integer id);
}
