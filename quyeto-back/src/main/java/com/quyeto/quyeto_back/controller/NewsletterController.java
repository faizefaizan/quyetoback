package com.quyeto.quyeto_back.controller;

import com.quyeto.quyeto_back.models.NewsletterEmail;
import com.quyeto.quyeto_back.repositories.NewsletterRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class NewsletterController {
    @Autowired
    NewsletterRepo newsletterRepo;

    @PostMapping("/newsletter")
    public NewsletterEmail newsletter(@RequestBody NewsletterEmail email){
        return newsletterRepo.save(email);
    }

}
