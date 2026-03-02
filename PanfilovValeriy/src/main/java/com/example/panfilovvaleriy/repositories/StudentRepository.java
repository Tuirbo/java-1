package com.example.panfilovvaleriy.repositories;

import com.example.panfilovvaleriy.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
