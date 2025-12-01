package com.registration.registration.controller;

import com.registration.registration.dto.RegisterRequest;
import com.registration.registration.dto.LoginRequest;
import com.registration.registration.entity.Customer;
import com.registration.registration.repo.CustomerRepository;
import com.registration.registration.repo.LoginHistoryRepository;
import com.registration.registration.service.AuthService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController<LoginHistory> {

    @Autowired
    private CustomerRepository repo;
    
    @Autowired
    private LoginHistoryRepository historyRepo;

    @Autowired
    private AuthService service;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {

        // Password match validation
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            return "Passwords do not match";
        }

        // Create Customer object
        Customer cust = new Customer();
        cust.setName(request.getName());
        cust.setEmail(request.getEmail());
        cust.setPhone(request.getPhone());
        cust.setPassword(request.getPassword()); // TODO: bcrypt hashing

        // Save to DB
        repo.save(cust);

        return "Registered Successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return service.login(request);
    }
        
        @GetMapping("/history/{username}")
        public List<com.registration.registration.entity.LoginHistory> getHistory(@PathVariable String username) {
            return historyRepo.findByUsername(username);}
        
        
    }

