package com.demo.DemoCRUD.cont;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.DemoCRUD.entity.Students;
import com.demo.DemoCRUD.service.StudentService;

@RestController 
public class MyController {
	
	@Autowired 

	private StudentService studentService ;

	

	@PostMapping("/addStudent")

	public Students addStudents(@RequestBody Students student) {

		return studentService.addStudents(student);

	}

	

	@GetMapping("/getStudents")

	public List<Students> getAllStudents(){

		return studentService.getAllStudent();

	

	}

	

	@PostMapping("/updateStudent")

	public Students updateStudent(@RequestBody Students student) {

		return studentService.updatedStudent(student);

	}

}
