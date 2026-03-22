package com.demo.FirstSpringBoot.app.Controller;

import com.demo.FirstSpringBoot.app.Model.User;
import com.demo.FirstSpringBoot.app.Service.UserSevice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserControler {
    private UserSevice userSevice;

    public UserControler(UserSevice userSevice) {
        this.userSevice = userSevice;
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
       User createdUser = userSevice.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }

    @PutMapping("/update")
    public ResponseEntity<User> updateUser(@RequestBody User user){
        User userUpdated = userSevice.updateUser(user);
        if(userUpdated==null) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(userUpdated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id){
       boolean isDleted = userSevice.deleteUser(id);
       if(isDleted==false) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
       else return ResponseEntity.noContent().build();
    }

    @GetMapping("/get")
    public List<User> getUsers(){
        return userSevice.getAllUsers();
    }


    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable int id){
        User user = userSevice.getUserById(id);
        if(user==null) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{userId}/orders/{orderId}")
    public ResponseEntity<User> getUserOrder(@PathVariable(value = "userId",required = false) int id,@PathVariable int orderId){
        User user = userSevice.getUserById(id);
        if(user==null) return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(user);
    }


    //Request param :- to search or filter . /search?name=adarsh
    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsers(@RequestParam(required = false,defaultValue = "lili") String name,
                                                  @RequestParam(required = false,defaultValue = "email") String email
    ){

        return ResponseEntity.ok(userSevice.searchUsers(name,email));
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



    // ExceptionHandling Method custom exception handling. locally.

//    @ExceptionHandler({IllegalArgumentException.class, NullPointerException.class}) // now handling multiple exception classes with same method.
//    public ResponseEntity<Map<String,Object>> handleIlligleArgumentException(Exception exc){ // this is genric now
//        Map<String , Object> errorResponse = new HashMap<>();
//
//        errorResponse.put("message",exc.getMessage());
//        errorResponse.put("timestamp", LocalDateTime.now());
//        errorResponse.put("status", HttpStatus.BAD_REQUEST.value());
//
//        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
//    }



    // defoult exception
   /* {
        "timestamp": "2025-12-30T16:44:20.974Z",
            "status": 500,
            "error": "Internal Server Error",
            "path": "/user/get"
    } */


}
