package com.gym.management.demo.controller;


import com.gym.management.demo.entity.Employee;
import com.gym.management.demo.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employee/")
public class EmployeeController {

    @Autowired
    private EmployeeRepo employeeRepo;

    @PostMapping("/register")
    public String saveEmp( @RequestParam String firstName,
                           @RequestParam String lastName,
                           @RequestParam Integer agee){

        Employee employee=new Employee();
        employee.setFirstName(firstName);
        employee.setLastName(lastName);
        employee.setAge(agee);
        employeeRepo.save(employee);
        return new String("employee saved successfully");
    }
}
