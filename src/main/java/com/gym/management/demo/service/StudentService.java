package com.gym.management.demo.service;

import com.gym.management.demo.entity.Student;
import com.gym.management.demo.repo.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Add student
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // Get student by ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // Update student
    public Optional<Student> updateStudent(Long id, Student request) {

        return studentRepository.findById(id)
                .map(student -> {
                    student.setName(request.getName());
                    student.setEmail(request.getEmail());
                    student.setAge(request.getAge());

                    return studentRepository.save(student);
                });
    }

    // Delete student
    public boolean deleteStudent(Long id) {

        if (!studentRepository.existsById(id)) {
            return false;
        }

        studentRepository.deleteById(id);
        return true;
    }
}
