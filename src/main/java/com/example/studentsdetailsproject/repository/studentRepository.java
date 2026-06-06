package com.example.studentsdetailsproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentsdetailsproject.entity.Student;

public interface studentRepository extends JpaRepository<Student, Integer>{
	
}
