package com.athiramk.studentgradetracker.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.athiramk.studentgradetracker.dto.StudentRequest;
import com.athiramk.studentgradetracker.model.Student;
import com.athiramk.studentgradetracker.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	private final StudentService studentService;

	public StudentController(StudentService studentService) {
	    this.studentService = studentService;
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Student> getStudent(@PathVariable Long id) {
		Student student = studentService.findById(id);
	    return ResponseEntity.ok(student);          // 200

	}

	@PostMapping 
	public ResponseEntity<Student> createStudent(@RequestBody StudentRequest request) {
	    Student created = studentService.create(request);
	    return ResponseEntity.status(HttpStatus.CREATED).body(created); // 201 not 200
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
	    studentService.delete(id);
	    return ResponseEntity.noContent().build();  // 204, no body
	}

}
