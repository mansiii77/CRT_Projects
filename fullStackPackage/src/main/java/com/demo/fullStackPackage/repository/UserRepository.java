package com.demo.fullStackPackage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.fullStackPackage.User;

public interface UserRepository  extends JpaRepository<User,Long>{

}
