package org.example.course;

import java.util.*;

public abstract class Course {
    private Scanner sc = new Scanner(System.in);
    public String getTitle() {
        return title;
    }

    public int getCourseCode() {
        return courseCode;
    }

    public ArrayList<Modules> getModules() {
        return modules;
    }

    public TreeMap<Date, Sessions> getSessions() {
        return sessions;
    }

    private int courseCode;
    private String title;
    private final ArrayList<Modules> modules = new ArrayList<>();
    private final TreeMap<Date,Sessions> sessions = new TreeMap<>();


    public void setCourseCode() {
        System.out.println("Enter the Course Code: ");
        this.courseCode = sc.nextInt();
        sc.nextLine();
    }


    public void setTitle() {
        System.out.println("Enter the Course Title: ");
        this.title = sc.nextLine();
        
    }

    public void setModules() {
        
        System.out.println("----------Enter the Modules----------");
        String t = "";
        String d = "";
        String ch = "";
        do{
            System.out.print("Enter The Name: ");
            t = sc.nextLine();
            System.out.print("Enter the Duration in Hours: ");
            d = sc.nextLine();
            Modules m = new Modules(t,d);
            modules.add(m);
            System.out.print("Add another Module? (Y/N)");
            ch = sc.nextLine();
        } while(ch.equalsIgnoreCase("y"));
        
    }

    public void setSessions() {
        
        System.out.println("----------Enter the Sessions----------");
        Date s = new Date();
        String t = "";
        String ch = "";
        do{
            System.out.print("Enter the Topic: ");
            t = sc.nextLine();
            System.out.print("Enter Date in DD/MM/YYYY format: ");
            String st = sc.nextLine();
            String[] dArray = st.split("/");
            Calendar calender = Calendar.getInstance();
            calender.set(
                    Integer.parseInt(dArray[2]),
                    Integer.parseInt(dArray[1])-1,
                    Integer.parseInt(dArray[0])
            );
            s = calender.getTime();
            Sessions s1 = new Sessions(s,t);
            sessions.put(s,s1);
            System.out.print("Add another Session? (Y/N)");
            ch = sc.nextLine();
        }while(ch.equalsIgnoreCase("y"));

        
    }

    abstract public void setCourseLocation();
}
