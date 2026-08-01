import java.util.Scanner;
public class bankapplication {
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);
        System.out.println(" enter name :");
        String name= sc.nextLine();
        System.out.println("enter address :");
        String address=sc.nextLine();
        System.out.println("phone number :");
        long phonenumber=sc.nextLong();
        System.out.println("intial deposit number :");
        double balance= sc.nextDouble();

        bankstructure bs=new bankstructure(name,address, phonenumber, balance);
        int option;
        do {
            System.out.println("\n***** select an option *****");
            System.out.println("1.withdraw amount");
            System.out.println("2.deposit amount");
            System.out.println("3.show balance");
            System.out.println("4.exit");
            System.out.println("enter your option :");
            option=sc.nextInt();
            switch (option){
                case 1:
                System.out.println("enter withdrawl amount: ");double withdraw= sc.nextDouble();bs.withdraw(withdraw);
                break;
                case 2:
                    System.out.println("enter deposit :");double deposit= sc.nextDouble();bs.deposit(deposit);
                    break;
                case 3:
                    bs.showbalance();
                    break;
                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                System.out.println("invalid option");
            }



        }while(option!=4);
        sc.close();



    }
}
