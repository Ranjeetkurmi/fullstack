package com.gym.management.demo.repo;

import com.gym.management.demo.entity.CustomerEnquiry;
import com.gym.management.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerEnRepo extends JpaRepository<CustomerEnquiry,Long> {
}
