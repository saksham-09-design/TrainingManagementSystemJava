package org.example.Exception;

public class EnrollmentAlreadyExistsException extends Exception{
    @Override
    public String getMessage(){
        return "The student is already enrolled in this course";
    }
}
