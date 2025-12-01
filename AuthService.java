package com.registration.registration.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.registration.registration.dto.LoginRequest;
import com.registration.registration.dto.RegisterRequest;
import com.registration.registration.entity.Customer;
import com.registration.registration.entity.LoginHistory;
import com.registration.registration.repo.CustomerRepository;
import com.registration.registration.repo.LoginHistoryRepository;

@Service
public class AuthService {

    @Autowired
    private CustomerRepository repo;

    @Autowired
    private LoginHistoryRepository historyRepo;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder encoder;

    public String register(RegisterRequest request) {

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            return "Password and Confirm Password do not match!";
        }

        if (repo.findByEmail(request.getEmail()).isPresent()) {
            return "Email is already registered!";
        }

        if (repo.findByPhone(request.getPhone()).isPresent()) {
            return "Phone number is already registered!";
        }

        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setPassword(encoder.encode(request.getPassword()));

        repo.save(customer);

        return "Registration Successful!";
    }

    public String login(LoginRequest request) {

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(), request.getPassword()
                )
        );

        if (auth.isAuthenticated()) {

            // Save login history
            LoginHistory history = new LoginHistory();
            history.setUsername(request.getUsername());
            history.setLoginTime(LocalDateTime.now());
            historyRepo.save(history);

            return "Login Successful!";
        }

        return "Invalid Credentials!";
        }
}
