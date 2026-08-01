package com.methods;

public class mobile {
    String model;
    double price;
    static String brand="oneplus";

    //static method
    static void brandinfo(){
        System.out.println("brand name :"+brand);
    }
    //instance method
    void mobileinfo(){
        System.out.println("model name :"+model);
        System.out.println("price :"+price);
    }
    public static void main(String[] args){
        mobile m=new mobile();
        m.model="nord ce";
        m.price=19000.00;

        m.brandinfo();
        m.mobileinfo();

    }
}
