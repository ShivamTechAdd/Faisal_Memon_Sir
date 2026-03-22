package com.demo.FirstSpringBoot;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AppStartUpRunner implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        System.out.println("CMD Runner has been started.");
    }
}
