package org.example.simplecrud.dao;

import org.example.simplecrud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentDao extends JpaRepository<Student,Long> {
}
