package org.example.entities;

import org.example.interfaces.Identifiable;
import org.example.interfaces.Nameable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;


public class Student extends Person implements Identifiable<Student>, Nameable<Student> {
    private final HashSet<String> skills = new HashSet<>();
    private final HashSet<String> coursesEnrolled = new HashSet<>();

    public HashSet<String> getSkills() {
        return skills;
    }

    public void setSkills() {
        Scanner sc = new Scanner(System.in);
        System.out.println("----------Enter the Skills----------");
        System.out.println("----------Input 0 When Done----------");
        String skill = "";
        do{
            System.out.print("Enter Skill: ");
            skill = sc.nextLine();
            if(skill.equalsIgnoreCase("0")) {
                skills.add(skill);
            }
        } while(!skill.equalsIgnoreCase("0"));
    }

    public HashSet<String> getCoursesEnrolled() {
        return coursesEnrolled;
    }

    public void setCoursesEnrolled() {
        Scanner sc = new Scanner(System.in);
        System.out.println("----------Enter the Courses----------");
        System.out.println("----------Input 0 When Done----------");
        String course = "";
        do{
            System.out.print("Enter Course: ");
            course = sc.nextLine();
            if(course.equalsIgnoreCase("0")) {
                coursesEnrolled.add(course);
            }
        } while(!course.equalsIgnoreCase("0"));
    }

    @Override
    public String toString(){
        String S = "ID = "+this.getId()+"\nName = "+this.getName();
        StringBuilder sk = new StringBuilder();
        for(String skl: this.skills){
            sk.append(skl).append(", ");
        }
        StringBuilder cr = new StringBuilder();
        for(String cour: this.coursesEnrolled){
            cr.append(cour).append(", ");
        }
        S += "\nSkills = "+sk + "\nCourses: "+cr;
        return S;
    }

    @Override
    public int searchByName(ArrayList<Student> std, String Name){
        boolean isNotFound = true;
        for(Student s: std){
            if(s.getName().equalsIgnoreCase(Name)){
                System.out.println("----------Student Found----------");
                System.out.println(s);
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
    public int searchById(ArrayList<Student> std, int id){
        boolean isNotFound = true;
        for(Student s: std){
            if(s.getId()==id){
                System.out.println("----------Student Found----------");
                System.out.println(s);
                break;
            }
        }
        if(isNotFound){
            return 0;
        }
        return 1;
    }
}
