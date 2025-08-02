package com.newconnection.newconnectiondemo.student;

public class studentNotfoundresponses extends RuntimeException{
    public studentNotfoundresponses(String message) {
        super(message);
    }

    public studentNotfoundresponses(String message, Throwable cause) {
        super(message, cause);
    }

    public studentNotfoundresponses(Throwable cause) {
        super(cause);
    }
}
