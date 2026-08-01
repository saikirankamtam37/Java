package com.inheritance;

public class Y extends X{

      public void method2() {
          System.out.println("this is a child class:");
    }
    public static void main() {
//          Y x=new Y();
//        System.out.println(x.a);
//        x.method1();
//
//        System.out.println("=========");
//    x.method2();
//upcasting()
    X x = new Y();
    // downcasting()
        System.out.println(x.a);
    Y y = (Y) x;
        System.out.println(y.a);
    y.method1();
        System.out.println("===================");
        y.method2();

    }
}
