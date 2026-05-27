package com.demo.department_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.department_service.entity.Department;

public interface DepartmentRepository
        extends JpaRepository<Department, Long> {

}