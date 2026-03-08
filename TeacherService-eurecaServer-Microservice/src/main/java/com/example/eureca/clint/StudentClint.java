package com.example.eureca.clint;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.eureca.StudentDto;
@FeignClient(name = "StudentService")
public interface StudentClint {

	@GetMapping("getall")
	public List getAll();
	
	@PostMapping("save")
	ResponseEntity save(@RequestBody StudentDto dto);
	
	
}
