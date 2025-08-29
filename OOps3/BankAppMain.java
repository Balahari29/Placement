
import java.util.*;
public class BankAppMain {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Welcome to Muzan Bank donate your money if you have");
        while(true){
        System.out.println("1.Create Account \n2.Deposit \n3.Withdraw \n4.Check Balance \n5.Exit");
            System.out.println("Enter choice: ");
            int choice=sc.nextInt();

            BankManager.handleUserOptions(sc, choice);
        }
    }
}
