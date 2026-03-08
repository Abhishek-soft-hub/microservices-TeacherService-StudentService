package com.example.eureca.conrtoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.eureca.entity.Student;
import com.example.eureca.service.StudentService;

import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.POST;

@RestController
@RequestMapping("student")
public class StudentController {

	@Autowired
	StudentService service;
	
	@PostMapping("save")
	public ResponseEntity save(@RequestBody Student s) {
		service.savestudent(s);
		return new ResponseEntity("student are save",  HttpStatus.CREATED);
	}
	
	@GetMapping("getall")
	public ResponseEntity getAll() {
		return new ResponseEntity(service.getallStudent(), HttpStatus.OK);
	}
	
	@DeleteMapping("delete/{id}")
	public ResponseEntity delete(@PathVariable int id) {
		service.deleteStudent(id);
		return new  ResponseEntity("student are delete", HttpStatus.OK);
	}
	
}
