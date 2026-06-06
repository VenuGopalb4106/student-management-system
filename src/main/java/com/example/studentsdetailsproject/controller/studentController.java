package com.example.studentsdetailsproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentsdetailsproject.entity.Student;
import com.example.studentsdetailsproject.repository.studentRepository;



@RestController
public class studentController {
	@Autowired
	studentRepository repo;
	
	//get all students
	@GetMapping("/students")
	public List<Student> getAllStudents(){
		List<Student> students=repo.findAll();
		return students;
		
	}
	
	//get by id
	@GetMapping("/students/{id}")
	public Student getStudent(@PathVariable int id) {
		Student student=repo.findById(id).orElse(null);
		return student;
	}
	
	@PostMapping("/students/add")
	public void createStudent(@RequestBody Student student) {
		repo.save(student);
	}
	
	@PutMapping("/students/update/{id}")
	public Student updateStudent(@PathVariable int id) {
	Student student=repo.findById(id).get();
	student.setName("raghu");
	student.setPercentage((float) 99.7);
	repo.save(student);
	return student;
	}
	
	@PutMapping("/students/updates/{id}")
	public Student updatesStudent(@PathVariable int id,@RequestBody Student updatedstudent) {
		Student student=repo.findById(id).orElse(null);
		if(student!=null) {
		student.setName(updatedstudent.getName());
		student.setBranchname(updatedstudent.getBranchname());
		student.setPercentage(updatedstudent.getPercentage());
		repo.save(student);
		
		return student;
		}
		return null;
	}
	
	@DeleteMapping("/students/delete/{id}")
	public void removeStudent(@PathVariable int id) {
		Student student =repo.findById(id).get();
		repo.delete(student);
				
	}
	

}
