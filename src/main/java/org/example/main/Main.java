package org.example.main;

import org.example.Exception.*;
import org.example.course.Course;
import org.example.course.InPersonCourse;
import org.example.course.OnlineCourse;
import org.example.entities.Student;
import org.example.entities.Trainer;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.TreeSet;

public class Main {
    private static final ArrayList<OnlineCourse> ocsList = new ArrayList<>();
    private static final ArrayList<InPersonCourse> ipcList = new ArrayList<>();
    private static final TreeSet<Student> sList = new TreeSet<>();
    private static final TreeSet<Trainer> tList = new TreeSet<>();
    private static final ArrayList<Enrollments> eList = new ArrayList<>();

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
        ArrayList<Trainer> list = new ArrayList<>(tList);
        int tr = t.searchById(list,id);
        if(tr==0){
            System.out.println("Trainer Not Found");
        }
    }

    public static void searchTrainer(String name){
        Trainer t = new Trainer();
        ArrayList<Trainer> list = new ArrayList<>(tList);
        int tr = t.searchByName(list, name);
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

    public static void addStudent(){
        Student s1 = new Student();
        s1.setName();
        s1.setId();
        s1.setSkills();
        sList.add(s1);
        System.out.println("Student added successfully.");
    }

    public static void displayStudent(){
        System.out.println("----------Students----------");
        for(Student s: sList){
            System.out.println(s);
            System.out.println("----------");
        }
    }

    public static void searchStudent(int id){
        Student t = new Student();
        ArrayList<Student> list = new ArrayList<>(sList);
        int tr = t.searchById(list,id);
        if(tr==0){
            System.out.println("Student Not Found");
        }
    }

    public static void searchStudent(String name){
        Student t = new Student();
        ArrayList<Student> list = new ArrayList<>(sList);
        int tr = t.searchByName(list, name);
        if(tr==0){
            System.out.println("Student Not Found");
        }
    }

    public static void deleteStudentById(int id){
        boolean isNotFound = true;
        for(Student t:sList){
            if(t.getId()==id){
                sList.remove(t);
                isNotFound = false;
                System.out.println("Student Removed Successfully!");
                break;
            }
        }
        if(isNotFound){
            System.out.println("Student Not Found");
        }
    }

    public static void addEnrollments() throws EnrollmentAlreadyExistsException, StudentNotFound, InvalidCourseCode {
        Scanner sc = new Scanner(System.in);
        Student temp = null;
        String sName="", cName="";
        System.out.println("Enter Enrollment ID: ");
        int eID = sc.nextInt();
        sc.nextLine();
        for(Enrollments e: eList){
            if(e.getEnrollmentId()==eID){
                throw new EnrollmentAlreadyExistsException();
            }
        }
        System.out.println("Enter Student ID: ");
        int sID = sc.nextInt();
        boolean isStudentFound = false;
        sc.nextLine();
        for(Student s: sList){
            if(s.getId()==sID){
                isStudentFound = true;
                temp = s;
                sName = s.getName();
                break;
            }
        }
        if(isStudentFound){
            boolean inPersonFound = false;
            boolean onlineFound = false;
            System.out.println("Enter Course Code: ");
            int cID = sc.nextInt();
            sc.nextLine();
            for(InPersonCourse i: ipcList){
                if(i.getCourseCode()==cID){
                    inPersonFound = true;
                    cName = i.getTitle();
                    break;
                }
            }
            if(!inPersonFound){
                for(OnlineCourse o: ocsList){
                    if(o.getCourseCode()==cID){
                        onlineFound = true;
                        cName = o.getTitle();
                        break;
                    }
                }
                if(onlineFound){
                    for(Enrollments ee: eList){
                        if(ee.getStudentId()==sID && ee.getCourseCode()==cID){
                            throw new EnrollmentAlreadyExistsException();
                        }
                    }
                    temp.setCoursesEnrolled(cName);
                    Enrollments e1 = new Enrollments(eID,sID,sName,cID,cName);
                    eList.add(e1);
                    Course.increaseNoOfStudent();
                    System.out.println("Enrollment Added Successfully!");
                } else{
                    throw new InvalidCourseCode();
                }
            } else{
                for(Enrollments ee: eList){
                    if(ee.getStudentId()==sID && ee.getCourseCode()==cID){
                        throw new EnrollmentAlreadyExistsException();
                    }
                }
                temp.setCoursesEnrolled(cName);
                Enrollments e1 = new Enrollments(eID,sID,sName,cID,cName);
                eList.add(e1);
                Course.increaseNoOfStudent();
                System.out.println("Enrollment Added Successfully!");
            }
        } else{
            throw new StudentNotFound();
        }
    }

    public static void checkEnrollments() throws StudentExceedException {
        int en = Course.getNoOfStudent();
        if(en==50){
            throw new StudentExceedException();
        }
    }

    public static void displayEnrollments(){
        System.out.println("----------Enrollments----------");
        for(Enrollments e: eList){
            System.out.println(e);
            System.out.println("----------");
        }
    }

    public static void searchEnrollmentById(int id){
        Enrollments e = new Enrollments();
        int res = e.searchById(eList,id);
        if(res==0){
            System.out.println("Enrollment Not Found.");
        }
    }

    public static void removeEnrollmentById(int id){
        boolean isNotEnroll = true;
        for(Enrollments e: eList){
            if(e.getEnrollmentId()==id){
                eList.remove(e);
                isNotEnroll = false;
                System.out.println("Enrollment Removed Successfully!");
                break;
            }
        }
        if(isNotEnroll){
            System.out.println("Enrollment Not Found!");
        }
    }

    public static void updateGrade(int enID, int grade) throws InvalidGradeException {
        if(grade < 1 || grade >100){
            throw new InvalidGradeException();
        }
        Enrollments e = null;
        boolean isEnroll = false;
        for(Enrollments e1: eList){
            if(e1.getEnrollmentId()==enID){
                e = e1;
                isEnroll = true;
                break;
            }
        }
        if(isEnroll){
            e.setGrade(grade);
        } else{
            System.out.println("Enrollment Not Found!");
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
            System.out.println("11. Add Student");
            System.out.println("12. Display Student");
            System.out.println("13. Search Student By ID");
            System.out.println("14. Search Student By Name");
            System.out.println("15. Delete Student By ID");
            System.out.println("16. Add Enrollment");
            System.out.println("17. Display Enrollment");
            System.out.println("18. Search Enrollment By ID");
            System.out.println("19. Delete Enrollment By ID");
            System.out.println("20. Update Grades By ID");
            System.out.println("Enter 0 For Exiting the Program.");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    String ch;
                    do{
                        int cType;
                        System.out.println("Enter the Type of Course");
                        System.out.println("1. Online Course\n2.In Person Course");
                        System.out.print("Enter Choice: ");
                        cType = sc.nextInt();
                        sc.nextLine();
                        addCourse(cType);
                        System.out.print("Add another course? (Y/N): ");
                        ch = sc.nextLine();
                    }while(ch.equalsIgnoreCase("y"));
                    break;
                case 2: getCourseList();
                    break;
                case 3:
                    System.out.print("Enter the Course Name: ");
                    String cName = sc.nextLine();
                    try {
                        showCourse(cName);
                    } catch (InvalidCourseCode ic){
                        System.out.println(ic.getMessage());
                    }
                    break;
                case 4:
                    System.out.print("Enter the Course Code: ");
                    int cCode = sc.nextInt();
                    sc.nextLine();
                    try {
                        showCourse(cCode);
                    } catch (InvalidCourseCode ic){
                        System.out.println(ic.getMessage());
                    }
                    break;
                case 5:
                    System.out.print("Enter the Course Code: ");
                    int dCode = sc.nextInt();
                    sc.nextLine();
                    try {
                        deleteCourse(dCode);
                    } catch (InvalidCourseCode ic){
                        System.out.println(ic.getMessage());
                    }
                    break;
                case 6:
                    String tCh;
                    do{
                        addTrainer();
                        System.out.print("Add another Trainer? (Y/N): ");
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
                case 11:
                    String sCh;
                    do{
                        addStudent();
                        System.out.print("Add another Student? (Y/N): ");
                        sCh = sc.nextLine();
                    }while(sCh.equalsIgnoreCase("y"));
                    break;
                case 12:
                    displayStudent();
                    break;
                case 13:
                    System.out.print("Enter Student ID: ");
                    int sId = sc.nextInt();
                    sc.nextLine();
                    searchStudent(sId);
                    break;
                case 14:
                    System.out.print("Enter Student Name: ");
                    String sName = sc.nextLine();
                    searchStudent(sName);
                    break;
                case 15:
                    System.out.print("Enter Student ID: ");
                    int sdId = sc.nextInt();
                    sc.nextLine();
                    deleteStudentById(sdId);
                    break;
                case 16:
                    String cEn;
                    do{
                        try {
                            checkEnrollments();
                            addEnrollments();
                        } catch(InvalidCourseCode i){
                            System.out.println(i.getMessage());
                        } catch(StudentNotFound s){
                            System.out.println(s.getMessage());
                        } catch(EnrollmentAlreadyExistsException e){
                            System.out.println(e.getMessage());
                        } catch(StudentExceedException s){
                            System.out.println(s.getMessage());
                        }
                        System.out.print("Add another Enrollment?(Y/N): ");
                        cEn = sc.nextLine();
                    }while(cEn.equalsIgnoreCase("y"));
                    break;
                case 17:
                    displayEnrollments();
                    break;
                case 18:
                    System.out.print("Enter Enrollment ID: ");
                    int enID = sc.nextInt();
                    sc.nextLine();
                    searchEnrollmentById(enID);
                    break;
                case 19:
                    System.out.print("Enter Enrollment ID: ");
                    int dEnID = sc.nextInt();
                    sc.nextLine();
                    removeEnrollmentById(dEnID);
                    break;
                case 20:
                    String addGd;
                    do {
                        System.out.print("Enter the Enrollment ID: ");
                        int gEnID = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter the Grade: ");
                        int grade = sc.nextInt();
                        sc.nextLine();
                        try {
                            updateGrade(gEnID, grade);
                        } catch (InvalidGradeException ig){
                            System.out.println(ig.getMessage());
                        }
                        System.out.print("Add another Grade? (Y/N): ");
                        addGd = sc.nextLine();
                    } while(addGd.equalsIgnoreCase("y"));
                default: System.out.println("Wrong choice please enter again.");
            }
        } while(choice != 0);
        sc.close();
    }
}