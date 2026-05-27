package com.demo.EmployeeManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.EmployeeManagement.entity.Employee;

public interface EmploymentRepository
        extends JpaRepository<Employee, Long> {

}