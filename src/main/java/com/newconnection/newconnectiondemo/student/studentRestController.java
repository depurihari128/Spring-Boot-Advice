package com.newconnection.newconnectiondemo.student;

import com.newconnection.newconnectiondemo.NewconnectiondemoApplication;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.rmi.StubNotFoundException;
import java.util.ArrayList;
import java.util.List;
@RestController
@RequestMapping("/api")
public class studentRestController {
    private List<Student> theStudent;
    @PostConstruct
    public void loadData(){
        theStudent=new ArrayList<>();
        theStudent.add(new Student("hari","depuri"));
        theStudent.add(new Student("krishna","depuri"));
        theStudent.add(new Student("Harikrishna","depuri"));
    }
    @GetMapping("/Student")
    public List<Student> getTheStudent(){
        return theStudent;
    }
    @GetMapping("/Student/{StudentId}")
    public Student getStudent(@PathVariable int StudentId){
        if((StudentId>= theStudent.size()) || (StudentId<0)){
            throw new studentNotfoundresponses("Student not found"+StudentId);
        }
        return theStudent.get(StudentId);
    }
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
