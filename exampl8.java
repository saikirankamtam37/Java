import java.util.Scanner;
public class exampl8 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter gender :");
        String Gender= sc.nextLine();
        System.out.println("Enter age: ");
        int age= sc.nextInt();
        if((age>=23 && Gender.equals("female")) || (age>=27 && Gender.equals("male"))){
            System.out.println("eligible for vote:");
        }else {
            System.out.println("not eligible for vote");
        }

        sc.close();
    }
    public void display(String Gender,int age){

    }
}
