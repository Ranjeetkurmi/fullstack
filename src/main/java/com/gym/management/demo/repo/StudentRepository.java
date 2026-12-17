package com.gym.management.demo.repo;



import com.gym.management.demo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

}

