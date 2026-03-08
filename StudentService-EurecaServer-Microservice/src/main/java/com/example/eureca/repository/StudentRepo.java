package com.example.eureca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.eureca.entity.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

}
