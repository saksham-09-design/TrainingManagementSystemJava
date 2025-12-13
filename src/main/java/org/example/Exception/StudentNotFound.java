package org.example.Exception;

public class StudentNotFound extends Exception{
    @Override
    public String getMessage(){
        return "Student ID not found in Database.";
    }
}
