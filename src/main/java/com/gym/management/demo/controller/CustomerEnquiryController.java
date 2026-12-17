package com.gym.management.demo.controller;


import com.gym.management.demo.entity.CustomerEnquiry;
import com.gym.management.demo.repo.CustomerEnRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customer/enquiry/")
public class CustomerEnquiryController {

    @Autowired
    private CustomerEnRepo customerEnRepo;

    @PostMapping("/save")
    public String save(@RequestParam String customerName,
                       @RequestParam String email,
                       @RequestParam String phoneNumber,
                       @RequestParam Integer budget,
                       @RequestParam String message){

        CustomerEnquiry customerEnquiry=new CustomerEnquiry();
        customerEnquiry.setCustomerName(customerName);
        customerEnquiry.setEmail(email);
        customerEnquiry.setPhoneNumber(phoneNumber);
        customerEnquiry.setBudget(budget);
        customerEnquiry.setMessage(message);
        customerEnRepo.save(customerEnquiry);

        return new String("Customer saved");

    }
}
