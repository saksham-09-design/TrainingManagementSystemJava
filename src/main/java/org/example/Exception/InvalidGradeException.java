package org.example.Exception;

public class InvalidGradeException extends Exception{
    @Override
    public String getMessage(){
        return "Grade must be between 0 and 100";
    }
}
