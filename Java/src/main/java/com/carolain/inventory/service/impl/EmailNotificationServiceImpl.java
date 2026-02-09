package com.carolain.inventory.service.impl;

import com.carolain.inventory.service.NotificationService;
import org.springframework.stereotype.Service;

@Service
public class EmailNotificationServiceImpl implements NotificationService {
    @Override
    public void sendAlert(String message) {
        // In a real app, you would use JavaMailSender here
        System.out.println("📧 EMAIL SENT: " + message);
    }
}