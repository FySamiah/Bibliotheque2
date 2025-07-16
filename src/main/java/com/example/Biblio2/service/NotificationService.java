package com.example.Biblio2.service;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    public void envoyerNotification(String email, String message) {
        // Ici, tu pourrais brancher un vrai service SMTP
        System.out.println("[NOTIFICATION] Email à " + email + " : " + message);
    }
} 