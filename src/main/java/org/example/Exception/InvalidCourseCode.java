package org.example.Exception;

public class InvalidCourseCode extends Exception{
    @Override
    public String getMessage(){
        return "Course Not Found, please recheck code";
    }
}
