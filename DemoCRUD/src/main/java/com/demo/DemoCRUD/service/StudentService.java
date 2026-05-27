package com.demo.DemoCRUD.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.DemoCRUD.entity.Students;
import com.demo.DemoCRUD.repo.StudentRepo;

@Service
public class StudentService {
	
	@Autowired

	private StudentRepo studentRepo ;

	

	public Students addStudents(Students student) {

		return studentRepo.save(student);

	}

	

	public List<Students> getAllStudent() {

		return studentRepo.findAll();

	}

	

	public Students updatedStudent(Students updatedStudent) {

		Optional<Students> student1 = studentRepo.findById(updatedStudent.getId());

		Students student = student1.get();

		student.setAge(updatedStudent.getAge());

		student.setDept(updatedStudent.getDept());

		student.setName(updatedStudent.getName());

		

		return studentRepo.save(student);

	}

	

	public Boolean deleteStudent(int id) {

		studentRepo.deleteById(id);

		return true;

	}



}
