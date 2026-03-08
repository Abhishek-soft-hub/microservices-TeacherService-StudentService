package com.example.eureca.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.eureca.StudentDto;
import com.example.eureca.clint.StudentClint;

@Service
public class TeacherServiceImpl implements TeacherSevice{

	@Autowired
	StudentClint clint;
	@Override
	public ResponseEntity getAllStudent() {
		
		return new ResponseEntity(clint.getAll(), HttpStatus.OK);
	}
	@Override
	public void save(StudentDto dto) {
		clint.save(dto);
		
	}

}
