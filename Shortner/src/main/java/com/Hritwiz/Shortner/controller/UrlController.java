
package com.Hritwiz.Shortner.controller;

import com.Hritwiz.Shortner.model.Url;
import com.Hritwiz.Shortner.model.User;
import com.Hritwiz.Shortner.service.UrlService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UrlController {

    @Autowired
    private UrlService urlService;

    //  SHORTEN URL (FIXED - PRG PATTERN)
    @PostMapping("/url/shorten")
    public String shortenUrl(@RequestParam String originalUrl,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) return "redirect:/login";

        Url url = urlService.createShortUrl(originalUrl, user);

        //  send data after redirect
        redirectAttributes.addFlashAttribute("shortUrl",
                "http://localhost:8080/" + url.getShortCode());

        return "redirect:/";
    }

    // redirect
    @GetMapping("/{shortCode}")
    public String redirect(@PathVariable String shortCode) {

        Url url = urlService.getOriginalUrl(shortCode);

        if (url == null) {
            return "redirect:/?error";  // better UX
        }

        // increment click count
        url.setClickCount(url.getClickCount() + 1);
        urlService.save(url);

        return "redirect:" + url.getOriginalUrl();
    }
}