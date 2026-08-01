import java.util.Scanner;
public class exampl7 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the name :");
        String name=sc.nextLine();

        System.out.println("enter the id :");
        int id= sc.nextInt();

        System.out.println("enter the phn num :");
        long phnno=sc.nextLong();
        sc.nextLine();

        System.out.println("enter the street :");
        String street=sc.nextLine();

        sc.close();
    }
    public void dispaly(String name,int id,long phnno,String street){

    }
}
