package com.example.demo;

import com.fasterxml.jackson.annotation.JsonProperty;   // ← NEW IMPORT
import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fname")
    @JsonProperty("fname")          // ← Accepts "fname" from JSON
    private String firstname;

    @Column(name = "lname")
    @JsonProperty("lname")          // ← Accepts "lname" from JSON
    private String lastname;

    @Column(name = "email")         // optional, but good to be explicit
    @JsonProperty("email")
    private String email;

    // Required empty constructor for JPA
    public Student() {
    }

    public Student(String firstname, String lastname, String email) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}