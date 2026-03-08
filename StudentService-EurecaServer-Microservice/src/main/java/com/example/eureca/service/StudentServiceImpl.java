package com.example.eureca.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.example.eureca.entity.Student;
import com.example.eureca.repository.StudentRepo;
import com.netflix.discovery.converters.Auto;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	StudentRepo repo;

	@Override
	public void savestudent(Student s) {
		repo.save(s);

	}

	@Override
	public List<Student> getallStudent() {

		return repo.findAll();
	}

	@Override
	public void deleteStudent(int id) {
		repo.deleteById(id);

	}

}
