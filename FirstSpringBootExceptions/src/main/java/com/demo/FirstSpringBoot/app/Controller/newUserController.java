
package com.demo.FirstSpringBoot.app.Controller;

import com.demo.FirstSpringBoot.app.Model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/newUser")
public class newUserController{
    private Map<Integer, User> userDb = new HashMap<>();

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

    // ?key=value ->Request parameter .
    // user/3 ->Path variable .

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
    public int sum(){
        return 100;
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable int id){
        if(!userDb.containsKey(id)) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        else return ResponseEntity.ok(userDb.get(id));
    }

    @GetMapping("/{userId}/orders/{orderId}")
    public ResponseEntity<User> getUserOrder(@PathVariable(value = "userId",required = false) int id,@PathVariable int orderId){
        if(!userDb.containsKey(id)) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        else{
            System.out.println(orderId);
            return ResponseEntity.ok(userDb.get(id));
        }
    }

    // multiple end point in one mapping
    @GetMapping({"/users","user/{id}"})
    public ResponseEntity<User> getUsers(@PathVariable int id){
        if(!userDb.containsKey(id)) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        else return ResponseEntity.ok(userDb.get(id));
    }

    //Request param :- to search or filter . /search?name=adarsh
    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsers(@RequestParam(required = false,defaultValue = "lili") String name){
        System.out.println(name);
        List<User> users = userDb.values().stream().filter(u -> u.getName().equalsIgnoreCase(name)).toList();
//        return ResponseEntity.ok(new ArrayList<>(userDb.values()));
        return ResponseEntity.ok(users);
    }
    //Dispather Servlet:-used for which controler to map.
    // maping handler:-user to manage maping of req within controler.

    @GetMapping("/info")
    public String getInfo(@RequestHeader("User-Agent") String userAgent){
        return "User agent " + userAgent;
    }


    //Most imp
    @GetMapping("/info1/{id}")
    public String getInfo1(
            @PathVariable int id,
            @RequestParam  String name,
            @RequestHeader("User-Agency") String userAgency
    ){
      return "User Agency : " + userAgency
      + " : "+ id
      +": "+name;
    }

}
