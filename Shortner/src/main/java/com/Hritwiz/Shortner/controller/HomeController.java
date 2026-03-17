package com.Hritwiz.Shortner.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.Hritwiz.Shortner.model.User;
import com.Hritwiz.Shortner.service.UrlService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private UrlService urlService;

@GetMapping("/")
public String home(Model model, HttpSession session) {

    User user = (User) session.getAttribute("loggedInUser");

    if (user != null) {
        model.addAttribute("urls", urlService.getUrlsByUser(user));
        model.addAttribute("username", user.getUsername());
    }

    return "Home";
}
}

