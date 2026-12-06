package com.vistula.studentcrud;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // Spring Data builds the SQL from the method name:
    // SELECT * FROM student WHERE UPPER(name) LIKE UPPER('%' || ? || '%')
    List<Student> findByNameContainingIgnoreCase(String name);
}
