package com.example.eureca.service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.eureca.StudentDto;

public interface TeacherSevice {
	
	public ResponseEntity getAllStudent();
	public void save(@RequestBody StudentDto dto);

}
