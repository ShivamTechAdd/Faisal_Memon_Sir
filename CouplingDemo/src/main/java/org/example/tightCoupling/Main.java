package org.example.tightCoupling;


public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService();
        userService.NotifyUser("Hare Krishna.");
    }
}