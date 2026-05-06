package com.athiramk.studentgradetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.athiramk.studentgradetracker.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // findById, save, delete, findAll already provided
}