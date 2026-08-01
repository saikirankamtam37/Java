package com.methods;

public class employee {
    int employeeId;
    String employeename;
    static String companyname="hp";

    static void companyinfo(){
        System.out.println("company name :"+companyname);
    }
    void employeeinfo(){
        System.out.println("id :"+employeeId);
        System.out.println("name :"+employeename);
    }
    public static void main(String[] args){
        employee e=new employee();
        e.employeeId=105;
        e.employeename="saikiran";

        e.employeeinfo();
        e.companyinfo();

    }

}
