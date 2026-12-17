package com.gym.management.demo.controller.university;


import com.gym.management.demo.entity.Student3;
import com.gym.management.demo.repo.StudentRepository2;
import com.gym.management.demo.repo.StudentRepository3;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/university/")
public class UniversityController {

    @Autowired
    private StudentRepository3 studentRepository3;

    @PostMapping("/register")
    public String registerStudent(
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam LocalDate dob,
            @RequestParam String gender,
            @RequestParam String email,
            @RequestParam String phoneNo,
            @RequestParam String address) {

        Student3 student=new Student3();
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setDob(dob);
        student.setGender(gender);
        student.setEmail(email);
        student.setPhoneNo(phoneNo);
        student.setAddress(address);
        studentRepository3.save(student);
        return new String("Student saved successfully");
    }
}
