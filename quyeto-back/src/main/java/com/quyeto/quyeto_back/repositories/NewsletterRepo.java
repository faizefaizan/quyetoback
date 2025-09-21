package com.quyeto.quyeto_back.repositories;

import com.quyeto.quyeto_back.models.NewsletterEmail;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface NewsletterRepo extends MongoRepository<NewsletterEmail, String> {
}
