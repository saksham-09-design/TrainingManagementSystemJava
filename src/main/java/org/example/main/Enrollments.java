package org.example.main;

import org.example.interfaces.Identifiable;

import java.util.ArrayList;

public class Enrollments implements Identifiable<Enrollments> {
    private int enrollmentId;
    private int studentId;
    private String studentName;
    private int courseCode;
    private String courseName;
    private int grade = -1;

    public Enrollments(){}
    public Enrollments(int enrollmentId, int StudentId, String studentName, int courseCode, String courseName) {
        this.enrollmentId = enrollmentId;
        this.studentId = StudentId;
        this.studentName = studentName;
        this.courseCode = courseCode;
        this.courseName = courseName;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourseCode() {
        return courseCode;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    @Override
    public String toString(){
        String s = "Enrollment ID: "+enrollmentId+"\nStudent ID: "+ studentId +"\nStudent Name: "+studentName;
        s += "\nCourse Code: "+courseCode+"\nCourse Name: "+courseName;
        if(grade!=-1){
            s += "\nGrade: "+grade;
        }
        s+= "\n----------";
        return s;
    }

    @Override
    public int searchById(ArrayList<Enrollments> list, int id) {
        boolean isNotFound = true;
        for(Enrollments e: list){
            if(e.getEnrollmentId()==id){
                System.out.println("----------Enrollment Found----------");
                System.out.println(e);
                isNotFound = false;
            }
        }
        if(isNotFound){
            return 0;
        }
        return 1;
    }
}
