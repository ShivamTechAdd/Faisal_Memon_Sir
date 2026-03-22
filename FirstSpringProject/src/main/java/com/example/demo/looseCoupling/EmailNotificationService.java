package com.example.demo.looseCoupling;

public class EmailNotificationService implements NotificationService {

    @Override
    public void send(String massege) {
        System.out.println("Email Notification:-"+massege);
    }
}
