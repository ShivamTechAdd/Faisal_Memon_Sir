package com.demo.FirstSpringBoot.app.Exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

//@ControllerAdvice    // or
@RestControllerAdvice  //Global Exception handler.
public class GlobalExceptionHandler {
private final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // ExceptionHandling Centralised method.
    @ExceptionHandler({IllegalArgumentException.class, NullPointerException.class,userNotFoundException.class}) // now handling multiple exception classes with same method.
    public ResponseEntity<Map<String,Object>> handleIlligleArgumentException(Exception exc){ // this is genric now
        logger.info("Error when finding user: ",exc);

        Map<String , Object> errorResponse = new HashMap<>();

        errorResponse.put("message",exc.getMessage());
        errorResponse.put("timestamp", LocalDateTime.now());
        errorResponse.put("status", HttpStatus.BAD_REQUEST.value());

        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String,Object>> handleMethodNotSupportedException(Exception exc){
        Map<String , Object> errorResponse = new HashMap<>();

        errorResponse.put("message",exc.getMessage());
        errorResponse.put("timestamp", LocalDateTime.now());
        errorResponse.put("status", HttpStatus.METHOD_NOT_ALLOWED.value());
        errorResponse.put("error", exc.getMessage());

        return new ResponseEntity<>(errorResponse,HttpStatus.METHOD_NOT_ALLOWED);
    }




}
