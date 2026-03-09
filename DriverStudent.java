import java.util.*;
import java.util.Scanner;
class Address{
    String area ;
    String city;
    int pincode;

    Address(String area, String city, int pincode){
        this.area = area;
        this.city = city;
        this.pincode = pincode;
    }
    void displayAddress(){
        System.out.println("Area : "+area+", City : "+city+" Pincode : "+pincode);
    }
}
class Education{
    String course;
    int yop; 
    double per;

    Education(String course, int yop, double per){
        this.course = course;
        this.yop = yop;
        this.per = per;
    }
    void displayEducation(){
        System.out.println("Course : "+course+", YoP : "+yop+", Percentage : "+per);
    }
}
class Student{
    static int id = 2342;
    String sid;
    String sname ;
    long contact;
    ArrayList<Education> edu = new ArrayList<Education>();
    Address address;

    {
        this.sid = "SID"+id++;
    }
    Student(String name, long contact, ArrayList<Education> edu, Address address){
        this.sname = name;
        this.contact = contact;
        this.edu = edu;
        this.address = address;
    }

    void displayStudent(){
        System.out.println();
        System.out.println("SID : "+sid);
        System.out.println("Name : "+sname);
        System.out.println("Contact : "+contact);
        address.displayAddress();

        for(Education ele : edu){
            ele.displayEducation();
        }
    }
}
class StudentManagement{
    ArrayList<Student> list = new ArrayList<Student>();

    void features(){
        for(  ;  ;  ){
            System.out.println("\n ****** WELCOME ******\n");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Update Student");
            System.out.println("5. Logout \n");
            System.out.println("Enter Your Option : ");
            int opt = new Scanner(System.in).nextInt();
            switch(opt){
                case 1 -> addStudent();
                case 2 -> viewStudent();
                case 3 -> removeStudent();
                case 4 -> updateStudent();
                case 5 -> {
                    System.out.println("\n Logout Successfully \n");
                    return;
                }
            }
        }
    }
    public void addStudent(){
        System.out.println("\n ADD STUDENT \n");
        System.out.print("Name : ");
        String name = new Scanner(System.in).nextLine();
        System.out.print("Contact : ");
        long contact = new Scanner(System.in).nextLong();
        System.out.print("Area : ");
        String area = new Scanner(System.in).nextLine();
        System.out.print("City : ");
        String city = new Scanner(System.in).next();
        System.out.print("Pincode : ");
        int pincode = new Scanner(System.in).nextInt();

        Address address = new Address(area, city, pincode);

        ArrayList<Education> edu = new ArrayList<Education>();

        for(  ;  ;  ){
            System.out.print("\n Course : ");
            String course = new Scanner(System.in).next();
            System.out.print("YoP : ");
            int yop = new Scanner(System.in).nextInt();
            System.out.print("Percentage : ");
            double per = new Scanner(System.in).nextDouble();

            Education obj = new Education(course, yop, per);
            edu.add(obj);

            System.out.print("Do you want to add more edu Info : ");
            String resp = new Scanner(System.in).next().toUpperCase();
            if(resp.equals("YES")){
                continue;
            }
            else{
                break;
            }
        }
        Student student = new Student(name, contact, edu, address);
        list.add(student);
    }
    public void viewStudent(){
        System.out.println("\n ***** VIEW STUDENT *****");
        System.out.println("1. View All");
        System.out.println("2. Search Student");
        System.out.println("Enter option : ");
        int opt = new Scanner(System.in).nextInt();
        
        switch(opt){
            case 1 -> viewAllStudent();
            case 2 -> searchStudent();
            case 3 -> {
                break;
            }
            default -> System.out.println("\n Invalid Input\n");
        }
    }
    public void searchStudent(){
        System.out.println("\n ***** Search Student *****");
        if(list.size() == 0){
            System.out.println("\n NO STUDENT DATA FOUND\n");
        }
        System.out.println("Enter sid : ");
        String sid = "SID"+new Scanner(System.in).nextInt();
        
        for(Student ele : list){
            if(sid.equals(ele.sid)){
                ele.displayStudent();
                return;
            }
        }
        System.out.println("\n STUDENT NOT FOUND \n");
    }
    public void viewAllStudent(){
        System.out.println("\n ***** VIEW ALL STUDENT *****\n");
        if(list.size() == 0){
            System.out.println("\n NO STUDENT DATA FOUND \n");
        }
        for(Student ele : list){
            ele.displayStudent();
        }
    }
    public void removeStudent(){
        System.out.println("\n***** REMOVE STUDENT *****\n");
        if(list.size() == 0){
            System.out.println("NO STUDENT DATA FOUND");
            return;
        }
        System.out.println("Enter SID : ");
        String sid = "SID"+ new Scanner(System.in).nextInt();

        Student removeStudent = null;
        for(Student ele : list){
            if(ele.sid.equals(sid)){
                removeStudent = ele;
                break;
            }
        }
        if(removeStudent != null ){
            list.remove(removeStudent);
            System.out.println("Student Removed Successfully");
        }
        else{
            System.out.println("Student Not Found");
        }
    }
    public void updateStudent(){
        System.out.println("\n***** UPDATE STUDENT ***** \n");
        if(list.size() == 0){
            System.out.println("\n NO STUDENT DATA FOUND \n");
            return;
        }
        System.out.println("Enter SID : ");
        String sid = "SID"+new Scanner(System.in).nextInt();

        for(Student ele : list){
            if(sid.equals(ele.sid)){
                System.out.println("1. Update Name");
                System.out.println("2. Update Contact");
                System.out.println("3. Update Address");
                System.out.println("4. Add Education");
                System.out.println("Enter Your Option : ");

                int opt = new Scanner(System.in).nextInt();
                switch(opt){
                    case 1 : { 
                        System.out.println("Enter New Name : ");
                        ele.sname = new Scanner(System.in).nextLine();
                    }
                    case 2 : { 
                        System.out.println("Enter New Contact : ");
                        ele.contact = new Scanner(System.in).nextLong();
                    }
                    case 3 : { 
                        System.out.println("Area : ");
                        String area = new Scanner(System.in).nextLine();

                        System.out.println("City : ");
                        String city = new Scanner(System.in).next();

                        System.out.println("City : ");
                        int pincode = new Scanner(System.in).nextInt();

                        ele.address = new Address(area, city, pincode);

                        System.out.println("Address Updated Successfully");
                    }
                    case 4 : {
                        System.out.println("Course : ");
                        String course = new Scanner(System.in).next();
                        
                        System.out.println("YoP : ");
                        int yop = new Scanner(System.in).nextInt();

                        System.out.println("Percentage: ");
                        double per = new Scanner(System.in).nextDouble();

                        ele.edu.add(new Education(course, yop, per));

                        System.out.println("Education Added Successfully");
                    }
                    default : {
                        System.out.println("Invalid Option");
                    }
                }
                return;
            }
        }
        System.out.println("\n STUDENT NOT FOUND\n");
    }
}
class DriverStudent{
    public static void main(String[] args){
        new StudentManagement().features();
    }
}