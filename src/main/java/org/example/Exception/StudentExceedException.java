package org.example.Exception;

public class StudentExceedException extends Exception{
    @Override
    public String getMessage(){
        return "Can't add more than 50 Students in this type of Course.";
    }
}