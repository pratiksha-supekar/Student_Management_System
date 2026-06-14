package com.service;

import java.io.Serializable;
import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.entity.Student;
import com.repository.StudentCRUDRepository;

@Service
public class StudentCRUDService {
	@Autowired
	private StudentCRUDRepository repository;
	
	public Serializable createStudent(Student student) {
	Serializable obj= repository.createStudent(student);
	return obj;
	
	}
	 
	public List<Student> getAllStudent(){
		List<Student> list = repository.getAllStudent();
		return list;
	}
	
	
	public void updateStudent(int id, Student student) {
		repository.updateStudent(id,student);
		
	}
	
	
	public void deleteStudent(int id) {
		repository.deleteStudent(id);
	}

	
	}
	

