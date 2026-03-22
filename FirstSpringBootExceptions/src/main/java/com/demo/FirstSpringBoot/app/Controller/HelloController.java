package com.demo.FirstSpringBoot.app.Controller;

import com.demo.FirstSpringBoot.app.Model.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public String sayHello(){
        return "Hello world";
    }

    @GetMapping("/user")
    //@RequestMapping(value = "/user",method = {RequestMethod.GET,RequestMethod.POST}) //At method level for multiple request.
    public User getUser(){
        return new User(1,"Adarsh","adarsh123@gmail.com");
    }

    @GetMapping("/operation")
    public int sum(@PathVariable int n){
        return n+100;
    }



}
