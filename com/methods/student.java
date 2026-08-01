package com.methods;

public class student {
    String studentname;
    int studentID;
    // static variable
    static String collegename="cjits";

    // static method
    public static void collegeinfo(){
        System.out.println("college name :"+collegename);

    }
    //instance method
    public void studentinfo(){
        System.out.println("student name :"+studentname);
        System.out.println("student id :" +studentID);
    }

    public static void main(String[] args){
        student s = new student();
        s.studentname="saikiran";
        s.studentID=101;

        s.studentinfo();
        s.collegeinfo();


    }

}
