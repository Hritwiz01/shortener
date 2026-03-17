//package com.Hritwiz.Shortner.controller;
//
//import com.Hritwiz.Shortner.model.Url;
//import com.Hritwiz.Shortner.service.UrlService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.bind.annotation.*;
//
//@Controller
//public class RedirectController {
//
//    @Autowired
//    private UrlService urlService;
//
//    @GetMapping("/{shortCode}")
//    public String redirect(@PathVariable String shortCode) {
//
//        Url url = urlService.getOriginalUrl(shortCode);
//
//        if (url == null) return "error";
//
//        urlService.incrementClickCount(url);
//
//        return "redirect:" + url.getOriginalUrl();
//    }
//}
