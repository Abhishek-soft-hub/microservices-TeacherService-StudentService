package com.example.eureca.service;

import java.util.List;

import com.example.eureca.entity.Student;

public interface StudentService {

	public void savestudent(Student s);
	public List<Student> getallStudent();
	public void deleteStudent(int id);
	
}
