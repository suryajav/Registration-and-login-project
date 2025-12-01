package com.registration.registration.security;

import com.registration.registration.entity.Customer;
import com.registration.registration.repo.CustomerRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private CustomerRepository repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Customer customer;

        // 🔥 First try Email
        customer = repo.findByEmail(username);

        // 🔥 If email not found → try Phone
        if (customer == null) {
            customer = repo.findByPhone(username);
        }

        // 🔥 If neither found → throw error
        if (customer == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }

        return User.builder()
                .username(customer.getEmail())   // Still use email as principal
                .password(customer.getPassword())
                .roles(customer.getRole())
                .build();
    }
}
