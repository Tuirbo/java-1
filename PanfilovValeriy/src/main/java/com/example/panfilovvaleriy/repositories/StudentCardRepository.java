package com.example.panfilovvaleriy.repositories;

import com.example.panfilovvaleriy.models.StudentCard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentCardRepository extends JpaRepository<StudentCard, Long> {
}
