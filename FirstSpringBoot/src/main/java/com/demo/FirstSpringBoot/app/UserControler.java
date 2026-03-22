package com.demo.FirstSpringBoot.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserControler {
    private Map<Integer,User> userDb = new HashMap<>();


    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody User user){
        userDb.putIfAbsent(user.getId(), user);
        System.out.println("User created:-'\n' Name:"+user.getName()+" email:"+user.getEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body("User created");
    }

    @PutMapping("/update")
    public ResponseEntity<User> updateUser(@RequestBody User user){
        if(!userDb.containsKey(user.getId())) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        else userDb.put(user.getId(),user);
//        return ResponseEntity.status(HttpStatus.CREATED).body(user);
        return new ResponseEntity<>(user,HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id){
        if(!userDb.containsKey(id)) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User Not Found");
        userDb.remove(id);
        return ResponseEntity.status(HttpStatus.FOUND).body("User deleted successfully");
    }

    @GetMapping("/get")
    public List<User> getUsers(){
        return new ArrayList<>(userDb.values());
    }

    @GetMapping("/oper")
    public int num(){
        return 100;
    }

}
