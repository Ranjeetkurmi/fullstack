package com.gym.management.demo.controller;






import com.gym.management.demo.dto.StudentRequest;
import com.gym.management.demo.entity.Student2;
import com.gym.management.demo.repo.StudentRepository2;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("/api/student2")
public class StudentController2 {

    private final StudentRepository2 studentRepository;

    public StudentController2(StudentRepository2 studentRepository) {
        this.studentRepository = studentRepository;
    }

    @PostMapping("/add2")
    public String addStudent(@RequestBody StudentRequest request) {

        Student2 student = new Student2();

        student.setStudentClass(request.getStudentClass());

        studentRepository.save(student);

        return "Student saved successfully!";
    }
}

