package com.Hritwiz.Shortner.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.Hritwiz.Shortner.model.User;
import jakarta.servlet.http.HttpSession;

import com.Hritwiz.Shortner.service.UrlService;

import org.springframework.beans.factory.annotation.Autowired;


@Controller
public class DashboardController {

    @Autowired
    private UrlService urlService;

    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) return "redirect:/login";

        model.addAttribute("urls", urlService.getUrlsByUser(user));
        model.addAttribute("username", user.getUsername());

        return "dashboard";
    }
}