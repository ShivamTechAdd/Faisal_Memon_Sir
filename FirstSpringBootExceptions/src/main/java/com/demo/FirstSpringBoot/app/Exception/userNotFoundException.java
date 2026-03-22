package com.demo.FirstSpringBoot.app.Exception;

//Custom Exception
public class userNotFoundException extends RuntimeException{

    public userNotFoundException(String message) {
        super(message);
    }

}
