package com.example.eureca.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.eureca.StudentDto;
import com.example.eureca.service.TeacherSevice;

@RestController
public class TeacherController {

	@Autowired
	TeacherSevice service;
	@GetMapping("teacher/students")
	public ResponseEntity getAllStudent() {
		return new ResponseEntity(service.getAllStudent(), HttpStatus.OK);
	}
	
	@PostMapping("teacher/student/save")
	public ResponseEntity save(@RequestBody StudentDto dto) {
		service.save(dto);
		return new ResponseEntity("student are save from teacher", HttpStatus.CREATED);
	}
}
