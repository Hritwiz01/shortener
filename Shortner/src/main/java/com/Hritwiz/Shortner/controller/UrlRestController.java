package com.Hritwiz.Shortner.controller;

import com.Hritwiz.Shortner.model.Url;
import com.Hritwiz.Shortner.model.User;
import com.Hritwiz.Shortner.service.UrlService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/url")
public class UrlRestController {

    @Autowired
    private UrlService urlService;

    // Create short URL (API)
    @PostMapping("/api/shorten")
    public Url shorten(@RequestParam String originalUrl,
                       HttpSession session) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            throw new RuntimeException("User not logged in");
        }

        return urlService.createShortUrl(originalUrl, user);
    }

    // Get URL details
    @GetMapping("/{shortCode}")
    public Url getUrl(@PathVariable String shortCode) {
        return urlService.getOriginalUrl(shortCode);
    }
}
