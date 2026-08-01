package com.example;

    public class student{
        //instance variable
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
//Task 1: Student Details
//Create a class Student with a static variable collegeName, instance variables studentName and studentId.
//Implement a static method collegeInfo() and an instance method studentInfo().
//Create an object of the Student class and call both methods to display:
//College Name : ABC College
//Student ID   : 101
//Student Name : Ravi
//Task 2: Mobile Details
//Create a class Mobile with a static variable brand, instance variables model and price.
//Implement a static method brandInfo() and an instance method mobileInfo().
//Create an object of the Mobile class and call both methods to display:
//Brand : Samsung
//Model : S24
//Price : 80000
//Task 3: Employee Details
//Create a class Employee with a static variable companyName, instance variables employeeId and employeeName.
//Implement a static method companyInfo() and an instance method employeeInfo().
//Create an object of the Employee class and call both methods to display:
//Company Name : Infosys
//Employee ID   : 1001
//Employee Name : Ram