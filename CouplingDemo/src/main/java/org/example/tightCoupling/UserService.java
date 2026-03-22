package org.example.tightCoupling;

public class UserService {
    NotificationService notificationService = new NotificationService();

    public void NotifyUser(String massege){
        notificationService.send("Jai shree Ram. "+massege);
    }
}
