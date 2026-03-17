package com.Hritwiz.Shortner.repository;
import com.Hritwiz.Shortner.model.Url;
import com.Hritwiz.Shortner.model.User;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface UrlRepository extends JpaRepository<Url, Long> {

    Url findByShortCode(String shortCode);

    List<Url> findByUser(User user);
}