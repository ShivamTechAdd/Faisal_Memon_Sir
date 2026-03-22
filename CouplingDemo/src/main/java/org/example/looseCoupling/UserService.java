package org.example.looseCoupling;

public class UserService {
    NotificationService notificationService;

    public UserService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    void NotifyUser(){
        notificationService.send("User");
    }

}
