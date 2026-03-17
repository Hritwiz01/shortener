package com.Hritwiz.Shortner.service;

import com.Hritwiz.Shortner.model.Url;
import com.Hritwiz.Shortner.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;


import com.Hritwiz.Shortner.model.User;

@Service
public class UrlService {

    @Autowired
    private UrlRepository urlRepository;

    public Url createShortUrl(String originalUrl, User user) {

        Url url = new Url();

        url.setOriginalUrl(originalUrl);
        url.setShortCode(generateShortCode());
        url.setClickCount(0);
        url.setCreatedAt(LocalDateTime.now());
        url.setExpiryDate(LocalDateTime.now().plusDays(30));
        url.setUser(user);

        return urlRepository.save(url);
    }

    public List<Url> getUrlsByUser(User user) {
        return urlRepository.findByUser(user);
    }

    private String generateShortCode() {
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 6; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }

        return sb.toString();
    }
    public Url getOriginalUrl(String shortCode) {

        Url url = urlRepository.findByShortCode(shortCode);

        if (url == null) {
            return null;
        }

        // check expiry
        if (url.getExpiryDate().isBefore(java.time.LocalDateTime.now())) {
            return null;
        }

        return url;
    }
    public void incrementClickCount(Url url) {
        url.setClickCount(url.getClickCount() + 1);
        urlRepository.save(url);

    }
    public void save(Url url) {
        urlRepository.save(url);
    }
}