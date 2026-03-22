package org.example.looseCoupling;

public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String massege) {
        System.out.println("Sms Notification:-"+massege);
    }

}
