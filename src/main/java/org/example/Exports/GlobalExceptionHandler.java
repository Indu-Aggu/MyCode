package org.example.Exports;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<Object> handleUserNotFound(CustomException ex){
        Map<String,Object> body=new HashMap<>();
        body.put("timeStamp", LocalDateTime.now());
        body.put("status",HttpStatus.NOT_FOUND);
        body.put("message",ex.getMessage());
        body.put("statusCode", HttpStatus.NOT_FOUND.value());
        return new ResponseEntity<>(body,HttpStatus.NOT_FOUND);
    }
}
