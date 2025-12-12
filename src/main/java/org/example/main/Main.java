package org.example.main;

import org.example.Exception.InvalidCourseCode;
import org.example.course.InPersonCourse;
import org.example.course.OnlineCourse;
import org.example.entities.Student;
import org.example.entities.Trainer;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final ArrayList<OnlineCourse> ocsList = new ArrayList<>();
    private static final ArrayList<InPersonCourse> ipcList = new ArrayList<>();
    private static ArrayList<Student> sList = new ArrayList<>();
    private static final ArrayList<Trainer> tList = new ArrayList<>();

    public static void addCourse(int type){
        if(type == 1){
            OnlineCourse c = new OnlineCourse();
            c.setCourseCode();
            c.setTitle();
            c.setModules();
            c.setSessions();
            c.setCourseLocation();
            ocsList.add(c);
        } else{
            InPersonCourse c = new InPersonCourse();
            c.setCourseCode();
            c.setTitle();
            c.setModules();
            c.setSessions();
            c.setCourseLocation();
            ipcList.add(c);
        }
        System.out.println("Course Added Successfully!");
    }

    public static void showCourse(int courseCode) throws InvalidCourseCode {
        OnlineCourse o1 = new OnlineCourse();
        InPersonCourse p1 = new InPersonCourse();
        int ro1 = o1.searchById(ocsList,courseCode);
        int rp1 = p1.searchById(ipcList, courseCode);

        if(ro1==0 && rp1==0){
            throw new InvalidCourseCode();
        }
    }

    public static void showCourse(String name) throws InvalidCourseCode {
        OnlineCourse o1 = new OnlineCourse();
        InPersonCourse p1 = new InPersonCourse();
        int ro1 = o1.searchByName(ocsList,name);
        int rp1 = p1.searchByName(ipcList, name);

        if(ro1==0 && rp1==0){
            throw new InvalidCourseCode();
        }
    }

    public static void deleteCourse(int Code) throws InvalidCourseCode {
        boolean isPer = true;
        boolean isNotDel = true;
        for(OnlineCourse o1: ocsList){
            if(o1.getCourseCode()==Code){
                ocsList.remove(o1);
                System.out.println("Course Removed!");
                isNotDel = false;
                isPer = false;
                break;
            }
        }
        if(isPer){
            for(InPersonCourse i1: ipcList){
                if(i1.getCourseCode()==Code){
                    ipcList.remove(i1);
                    isNotDel = false;
                    System.out.println("Course Removed!");
                    break;
                }
            }
        }
        if(isNotDel){
            throw new InvalidCourseCode();
        }
    }

    public static void getCourseList(){
        System.out.println("==========Online Courses==========");
        for(OnlineCourse o: ocsList){
            System.out.println(o.getCourseCode()+" ----- "+o.getTitle());
        }
        System.out.println("==========In Person Courses==========");
        for(InPersonCourse i: ipcList){
            System.out.println(i.getCourseCode()+" ----- "+i.getTitle());
        }
    }

    public static void addTrainer(){
        Trainer t = new Trainer();
        t.setName();
        t.setId();
        t.setExpertise();
        tList.add(t);
        System.out.println("Trainer Added Successfully");
    }

    public static void displayTrainer(){
        System.out.println("----------Trainers----------");
        for(Trainer t : tList){
            System.out.println(t);
            System.out.println("--------------------");
        }
    }

    public static void searchTrainer(int id){
        Trainer t = new Trainer();
        int tr = t.searchById(tList,id);
        if(tr==0){
            System.out.println("Trainer Not Found");
        }
    }

    public static void searchTrainer(String name){
        Trainer t = new Trainer();
        int tr = t.searchByName(tList, name);
        if(tr==0){
            System.out.println("Trainer Not Found");
        }
    }

    public static void deleteTrainerById(int id){
        boolean isNotFound = true;
        for(Trainer t:tList){
            if(t.getId()==id){
                tList.remove(t);
                isNotFound = false;
                System.out.println("Trainer Removed Successfully!");
                break;
            }
        }
        if(isNotFound){
            System.out.println("Trainer Not Found");
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("==========Welcome to Training Management System==========");
        int choice;
        do{
            System.out.println("1. Add Course");
            System.out.println("2. View Courses List");
            System.out.println("3. Search Course by Name");
            System.out.println("4. Search Course by Course Code");
            System.out.println("5. Delete Course by Course Code");
            System.out.println("6. Add Trainer");
            System.out.println("7. Display Trainer");
            System.out.println("8. Search Trainer By ID");
            System.out.println("9. Search Trainer By Name");
            System.out.println("10. Delete Trainer By ID");
            System.out.println("Enter 0 For Exiting the Program.");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    String ch="";
                    do{
                        int cType;
                        System.out.println("Enter the Type of Course");
                        System.out.println("1. Online Course\n2.In Person Course");
                        cType = sc.nextInt();
                        sc.nextLine();
                        addCourse(cType);
                        System.out.println("Add another course? (Y/N)");
                        ch = sc.nextLine();
                    }while(ch.equalsIgnoreCase("y"));
                    break;
                case 2: getCourseList();
                    break;
                case 3:
                    System.out.println("Enter the Course Name: ");
                    String cName = sc.nextLine();
                    try {
                        showCourse(cName);
                    } catch (InvalidCourseCode ic){
                        System.out.println(ic.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Enter the Course Code: ");
                    int cCode = sc.nextInt();
                    sc.nextLine();
                    try {
                        showCourse(cCode);
                    } catch (InvalidCourseCode ic){
                        System.out.println(ic.getMessage());
                    }
                    break;
                case 5:
                    System.out.println("Enter the Course Code: ");
                    int dCode = sc.nextInt();
                    sc.nextLine();
                    try {
                        deleteCourse(dCode);
                    } catch (InvalidCourseCode ic){
                        System.out.println(ic.getMessage());
                    }
                    break;
                case 6:
                    String tCh="";
                    do{
                        addTrainer();
                        System.out.println("Add another Trainer? (Y/N)");
                        tCh = sc.nextLine();
                    }while(tCh.equalsIgnoreCase("y"));
                    break;
                case 7:
                    displayTrainer();
                    break;
                case 8:
                    System.out.print("Enter Trainer ID: ");
                    int tId = sc.nextInt();
                    sc.nextLine();
                    searchTrainer(tId);
                    break;
                case 9:
                    System.out.print("Enter Trainer Name: ");
                    String tName = sc.nextLine();
                    searchTrainer(tName);
                    break;
                case 10:
                    System.out.print("Enter Trainer ID: ");
                    int tdId = sc.nextInt();
                    sc.nextLine();
                    deleteTrainerById(tdId);
                    break;
                default: System.out.println("Wrong choice please enter again.");
            }
        } while(choice != 0);
        sc.close();
    }
}
