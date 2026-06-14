package com.controller;
import java.util.List;

import java.io.Serializable;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.entity.Student;
import com.service.StudentCRUDService;

@RestController
public class StudentCRUDController {
@Autowired
	private StudentCRUDService service;

@PostMapping(path ="/create")
public Serializable createStudent(@RequestBody Student student) {
	Serializable obj = service.createStudent(student);
	return obj;
}


	@GetMapping("/list")
	public List<Student> getAllStudent(){
		List<Student> list = service.getAllStudent();
	   return list;
	}
	
	
	@PutMapping("/update")
	public void updateStudent ( @RequestParam(name="id")int id, @RequestBody Student student) {
		service.updateStudent(id,student);
	}
	
	@DeleteMapping(path="/delete")
	public void deleteStudent( @RequestParam(name="id")int id) {
		service.deleteStudent(id);
	}
	
	
}
