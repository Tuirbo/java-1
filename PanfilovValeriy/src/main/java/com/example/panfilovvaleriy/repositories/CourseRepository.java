package com.example.panfilovvaleriy.repositories;

import com.example.panfilovvaleriy.models.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
