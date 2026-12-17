package com.gym.management.demo.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "students2")
public class Student2 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentClass;

    public Long getId() {
        return id;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(String studentClass) {
        this.studentClass = studentClass;
    }
}

