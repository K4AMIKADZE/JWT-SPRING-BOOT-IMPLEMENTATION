package com.example.jwt_demo.controller;

import com.example.jwt_demo.model.User;
import com.example.jwt_demo.repository.UserRepository;
import jakarta.annotation.security.RolesAllowed;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/test")
public class TestController {


    @Autowired
    UserRepository userRepository;


    @GetMapping("/all")
    public String allAccess() {
        return "Public Content";
    }

    @GetMapping("/user")
    @RolesAllowed("USER")
    public String userAccess() {
        return "User Content";
    }

    @GetMapping("/admin")
    @RolesAllowed("ADMIN")
    public String adminAccess() {
        return "Admin Content";
    }

    @GetMapping("/me")
    public List<User> me() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        List<User> items = userRepository.findUsersByGmail(authentication.getName());

        System.out.println(authentication.getName());
        System.out.println(authentication.isAuthenticated());
        System.out.println(authentication.getCredentials());
        System.out.println(authentication.getDetails());

        return items;
    }

    @GetMapping("/me/{item}")
    public String me2(@PathVariable String item) {
        return item;
    }

}