package com.startahb.student_enrollment.repository;


import com.startahb.student_enrollment.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
