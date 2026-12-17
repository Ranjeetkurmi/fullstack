package com.gym.management.demo.repo;


import com.gym.management.demo.entity.Student2;
import com.gym.management.demo.entity.Student3;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository3
        extends JpaRepository<Student3, Long> {

}
