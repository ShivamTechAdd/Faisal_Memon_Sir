package com.example.demo;

import com.example.demo.firstSpring.GreetingService;
import com.example.demo.looseCoupling.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationBeanContext.xml");

        GreetingService greetingService = (GreetingService) applicationContext.getBean("myBean");
        greetingService.sayHello();

        // looseCoupling demo.

        UserService userService = (UserService) applicationContext.getBean("UserService");
        userService.NotifyUser();

    }
}
