package com.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.entity.Employee;

//import com.demo.EmployeeManagement.entity.Employee;

public interface EmployeeRepository extends  JpaRepository<Employee, Long> {

}
