package com.demo.fullStackPackage;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class User {

    @Id
    @GeneratedValue
    private Long id;

    private String username;
    private String name;
    private String email;

    // Getter Setter for id
    public Long getId() {

        return id;
    }

    public void setId(Long id) {

        this.id = id;
    }

  
    public String getUsername() {

        return username;
    }

    public void setUsername(String username) {

        this.username = username;
    }

    // Getter Setter for name
    public String getName() {

        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    // Getter Setter for email
    public String getEmail() {

        return email;
    }

    public void setEmail(String email) {

        this.email = email;
    }
}