package org.example.course;

import org.example.interfaces.Identifiable;
import org.example.interfaces.Nameable;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import java.util.Scanner;

public class InPersonCourse extends Course implements Identifiable<InPersonCourse>, Nameable<InPersonCourse> {

    private final String type = "In Person Course";
    private String loc = "";


    @Override
    public int searchByName(ArrayList<InPersonCourse> list, String name){
        boolean isNotFound = true;
        for(InPersonCourse c: list){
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
    public int searchById(ArrayList<InPersonCourse> list, int id){
        boolean isNotFound = true;
        for(InPersonCourse c: list){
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
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Location: ");
        this.loc = sc.nextLine();
    }

    @Override
    public String toString(){
        StringBuilder s = new StringBuilder();
        s = new StringBuilder("Course Code: " + this.getCourseCode() + "\nCourse Title: " + this.getTitle());
        s.append("\nCourse Type: In Person Course \nCourse Location: ").append(this.loc);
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
