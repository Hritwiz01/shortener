package com.Hritwiz.Shortner.controller;

import com.Hritwiz.Shortner.model.User;
import com.Hritwiz.Shortner.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.*;


import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/login")
    public String login() {
        return "login";
    }
    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {

        System.out.println("Saving user: " + user.getUsername()); // DEBUG

        userRepository.save(user);

        return "redirect:/login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String username,
                            @RequestParam String password,
                            HttpSession session) {

        User user = userRepository.findByUsername(username);

        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("loggedInUser", user);

            return "redirect:/";  // ✅ CHANGED
        }

        return "redirect:/login?error";
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();   // 🔥 destroy session

        return "redirect:/";    // ✅ redirect to HOME (changed)
    }
}