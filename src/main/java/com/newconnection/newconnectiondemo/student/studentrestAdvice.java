package com.newconnection.newconnectiondemo.student;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.rmi.StubNotFoundException;

@RestControllerAdvice
public class studentrestAdvice {
    @ExceptionHandler
    public ResponseEntity<studenterrorresponses> handleException (StubNotFoundException exc){
        studenterrorresponses error=new studenterrorresponses();
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());
        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler
    public ResponseEntity<studenterrorresponses> handleException(Exception exc){
        studenterrorresponses error=new studenterrorresponses();
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());
        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
    }
}
