package org.example.looseCoupling;

public class MainApp {
    public static void main(String[] args) {

        NotificationService notificationService1 =  new EmailNotificationService();
        UserService userService1 = new UserService(notificationService1);
        userService1.NotifyUser();

        NotificationService notificationService2 =  new SmsNotificationService();
        UserService userService2 = new UserService(notificationService2);
        userService2.NotifyUser();

    }
}
