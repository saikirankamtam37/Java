import java.util.*;
public class bankprocessor {
    public static void main(String[] args){

        //ELC
        Bankaccount bank=new Bankaccount(100,"saikiran",20000);
        System.out.println("current balance:"+bank.getBalance());

        System.out.println("=================");
        bank.deposit(1000);
        bank.withdraw(1000);
    }
}
