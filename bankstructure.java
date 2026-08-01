
import java.util.Scanner;
public class bankstructure
{
   String customername;
   String customeraddress;
   long phonenumber;
   double balance;

   bankstructure(String customername,String customeraddress,long phonenumber,double balance){
       this.customername=customername;
       this.customeraddress=customeraddress;
       this.phonenumber=phonenumber;
       this.balance=balance;
       System.out.println("Account created successfully :");
   }
    public void deposit(double amount){
        if(balance>=amount) {
            System.out.println("ivalid deposit amount :");
        }else {
            balance += amount;

            System.out.println();
            System.out.println("updated amount :" +balance);

        }

    }
    public void withdraw(double amount){
        if(amount<0) {
            System.out.println("invalid withdrawl balance");
        } else if (amount>balance) {
            System.out.println("insuffient funds :");
        }else {
            balance = balance - amount;
            System.out.println("withdraw sucessfully,remaining balance :" + balance);
        }

    }
    public void showbalance(){
        System.out.println("display the current balance :"+balance);
    }


}
