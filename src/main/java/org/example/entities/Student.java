package org.example.entities;

import org.example.interfaces.Identifiable;
import org.example.interfaces.Nameable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;


public class Student extends Person implements Identifiable<Student>, Nameable<Student>, Comparable<Student>{
    private final HashSet<String> skills = new HashSet<>();
    private final HashSet<String> coursesEnrolled = new HashSet<>();

    public void setSkills() {
        Scanner sc = new Scanner(System.in);
        System.out.println("----------Enter the Skills----------");
        System.out.println("----------Input 0 When Done----------");
        String skill;
        do{
            System.out.print("Enter Skill(0 When Done): ");
            skill = sc.nextLine();
            if(!skill.equalsIgnoreCase("0")) {
                skills.add(skill);
            }
        } while(!skill.equalsIgnoreCase("0"));
    }

    public void setCoursesEnrolled(String course) {
        coursesEnrolled.add(course);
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
    public int compareTo(Student o) {
        return Integer.compare(this.getId(),o.getId());
    }
}
