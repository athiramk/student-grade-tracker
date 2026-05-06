package com.athiramk.studentgradetracker.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.athiramk.studentgradetracker.dto.StudentRequest;
import com.athiramk.studentgradetracker.exception.StudentNotFoundException;
import com.athiramk.studentgradetracker.model.Student;
import com.athiramk.studentgradetracker.repository.StudentRepository;

@Service
public class StudentService {

  
    //private final Map<Long, Student> students = new HashMap<>();
    //private long nextId = 1;
	
	private final StudentRepository studentRepository;
	
	public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student findById(Long id) {
        Optional<Student> optional = studentRepository.findById(id);
        Student student = optional.orElseThrow(() -> new StudentNotFoundException(id));
        return student;
        
        /** short hand - method chaining
         * 
         return studentRepository.findById(id)
        .orElseThrow(() -> new StudentNotFoundException(id));
        
         */
        
    }

    public Student create(StudentRequest request) {
        //Student student = new Student(nextId++, request.getName(), request.getAge());
        //students.put(student.getId(), student);
    	//return student;
    	
    	Student student = new Student();
        student.setName(request.getName());
        student.setAge(request.getAge());
    	
        return studentRepository.save(student);
    }

    public void delete(Long id) {
        Student student = studentRepository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException(id));
        studentRepository.delete(student);
    }
}