package com.demo.FirstSpringBoot.app.Service;

import com.demo.FirstSpringBoot.app.Controller.UserControler;
import com.demo.FirstSpringBoot.app.Exception.userNotFoundException;
import com.demo.FirstSpringBoot.app.Model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserSevice {
    private Map<Integer, User> userDb = new HashMap<>();

    private final Logger logger = LoggerFactory.getLogger(UserControler.class); //Logings

    public User createUser(User user) {
        logger.info("Creating user....info");
        logger.debug("Creating user....debug");
        logger.trace("Creating user....trace");
        logger.warn("Creating user....warn");
        logger.error("Creating user....error");
        System.out.println(user.getEmail());
        userDb.putIfAbsent((user.getId()),user);
        return user;
    }

    public User updateUser(User user) {
//        if(!userDb.containsKey(user.getId())) throw new IllegalArgumentException("User with id :-" + user.getId() +" Not found");
        if(!userDb.containsKey(user.getId())) throw new userNotFoundException("User with id :-" + user.getId() +" Not found"); //custom exception
        else userDb.put(user.getId(),user);
        return user;
    }

    public boolean deleteUser(int id) {
        if(!userDb.containsKey(id)) return false;
        userDb.remove(id);
        return true;
    }

    public List<User> getAllUsers() {
        if(userDb.isEmpty()) throw  new NullPointerException("No user found in database");
        return new ArrayList<>(userDb.values());
    }


    public User getUserById(int id) {
        return userDb.get(id);
    }

    public List<User> searchUsers(String name, String email) {
        return userDb.values().stream().filter(u -> u.getName().equalsIgnoreCase(name))
                .filter(u -> u.getEmail().equalsIgnoreCase(email)).toList();
    }

}
















