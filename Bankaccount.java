import java.util.*;
public class Bankaccount {
    int accountnum;
    String accountholder;
    double balance;

    Bankaccount(int accountnum,String accountholder,double balance){
        this.accountnum=accountnum;
        this.accountholder=accountholder;
        this.balance=balance;
        System.out.println("sucessfully updated bank details");
    }

    //getters
    public int getAccountnum() {

        return accountnum;
    }

    public String getAccountholder() {

        return accountholder;
    }

    public double getBalance() {

        return balance;
    }

    //setters

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void display(){
        System.out.println("Account no:"+accountnum);
        System.out.println("Account holder:"+accountholder);
        System.out.println("Bal :"+balance);
    }

    //blc
    public void deposit(double amount){
        if(balance>=amount){
            balance += amount;
            System.out.println();
            System.out.println("updated ammount :" +balance);

        }
        else{
            System.out.println("insuffient balance");
        }


        }
    public void withdraw(double amount){
        if((balance> amount) && (amount > 0)){
            balance=balance-amount;
            System.out.println("withdraw sucessfully :" + balance);
        }else{
            System.out.println("insuffient amount");
        }
    }
}
