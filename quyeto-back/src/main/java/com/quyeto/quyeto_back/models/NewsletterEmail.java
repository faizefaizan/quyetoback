package com.quyeto.quyeto_back.models;

public class NewsletterEmail {
    private String email;


    public NewsletterEmail() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "NewsletterEmail{" +
                "email='" + email + '\'' +
                '}';
    }
}
