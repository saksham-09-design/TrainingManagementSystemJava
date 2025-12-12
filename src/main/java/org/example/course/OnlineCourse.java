package org.example.course;

import org.example.interfaces.Identifiable;
import org.example.interfaces.Nameable;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;

public class OnlineCourse extends Course implements Identifiable<OnlineCourse>, Nameable<OnlineCourse> {

    String loc = "";

    @Override
    public int searchByName(ArrayList<OnlineCourse> list, String name){
        boolean isNotFound = true;
        for(OnlineCourse c: list){
            if(c.getTitle().equalsIgnoreCase(name)){
                System.out.println("----------Course Found----------");
                System.out.println(c);
                isNotFound = false;
                break;
            }
        }
        if(isNotFound){
            return 0;
        }
        return 1;
    }

    @Override
    public int searchById(ArrayList<OnlineCourse> list, int id){
        boolean isNotFound = true;
        for(OnlineCourse c: list){
            if(c.getCourseCode()==id){
                System.out.println("----------Course Found----------");
                System.out.println(c);
                isNotFound = false;
                break;
            }
        }
        if(isNotFound){
            return 0;
        }
        return 1;
    }

    @Override
    public void setCourseLocation() {
        this.loc = "Virtual";
    }

    @Override
    public String toString(){
        StringBuilder s = new StringBuilder();
        s = new StringBuilder("Course Code: " + this.getCourseCode() + "\nCourse Title: " + this.getTitle());
        s.append("\nCourse Type: Online Course \nCourse Location: ").append(this.loc);
        s.append("\n==========Course Modules==========\n");
        for(Modules m1: this.getModules()){
            s.append(m1.getModuleTitle()).append(" : ").append(m1.getModuleDuration()).append(" Hours").append("\n");
        }
        s.append("==========Course Sessions==========\n");
        for(Map.Entry<Date, Sessions> s1: this.getSessions().entrySet()){
            Sessions s2 = s1.getValue();
            s.append(s2.getSessionTopic()).append(" : ");
            Date sd = s2.getSessionDT();
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            s.append(sdf.format(sd)).append("\n");
        }
        return s.toString();
    }
}
