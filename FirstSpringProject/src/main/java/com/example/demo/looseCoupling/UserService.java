package com.example.demo.looseCoupling;

import org.springframework.beans.factory.annotation.Qualifier;

public class UserService {
    NotificationService notificationService;

//    public UserService(NotificationService notificationService) {
//        this.notificationService = notificationService;
//    }

    public void NotifyUser(){
        notificationService.send("User");
    }

    public void setNotificationService(EmailNotificationService notificationService) { //setter injection.
        this.notificationService=notificationService;
    }

}
