package com.gym.management.demo.repo;


import com.gym.management.demo.entity.Student2;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository2
        extends JpaRepository<Student2, Long> {

}
