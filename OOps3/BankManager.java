
import java.util.*;
public class BankManager {
    Scanner sc=new Scanner(System.in);
    private static User[] users = new User[5];
    
    public static User getUserbyAccountNumber(int accNum){
        for(User user:users){
            if(user != null && user.getAccountNumber()==accNum){
            return user;
            }
        }
        return null;
    }
    public static void handleUserOptions(Scanner sc,int choice){
        try {
            switch (choice) {
                case 1:
                    if(User.userCount>=5){
                        System.out.println("Only 5 accounts can create per day,limit is over.");
                        break;
                    }
                    sc.nextLine();
                    System.out.print("Enter name:");
                    String name =sc.nextLine();

                    System.out.print("Enter initial Deposit:");
                    double initDeposit=sc.nextDouble();

                    System.out.print("1.Regular / 2.Premium");
                    int type =sc.nextInt();
                    if(type==1){
                        users[User.userCount]=new Regularaccount(name, initDeposit);
                    }
                    else{
                        users[User.userCount]=new PremiumAccount(name, initDeposit);
                    }
                    System.out.println("Account created! Account Number: " + users[User.userCount - 1].getAccountNumber());
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int accDep=sc.nextInt();
                    User userDep =getUserbyAccountNumber(accDep);
                    if(userDep!=null){
                        System.out.print("Enter Amount to Deposit: ");
                        double amtDep=sc.nextDouble();
                        if(!Transactionsutils.isValidAmount(amtDep)){
                            System.out.println("Invalid amount");
                            break;
                        }
                        ((BankInterface)userDep).deposit(amtDep);
                    }
                    else{
                        System.out.println("Account not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    int accWith=sc.nextInt();
                    User userWith=getUserbyAccountNumber(accWith);
                    if(userWith!=null){
                        System.out.print("Enter Amount to Withdraw: ");
                        double amtWith=sc.nextDouble();
                        if(!Transactionsutils.isValidAmount(amtWith)){
                            System.out.println("Invalid amount");
                            break;
                        }
                        try {
                            ((BankInterface)userWith).withdraw(amtWith);
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    else{
                        System.out.println("Account not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number:");
                    int accDet=sc.nextInt();
                    User userDet=getUserbyAccountNumber(accDet);
                    if(userDet!=null){
                        ((BankInterface)userDet).displayDetails();
                    }
                    else{
                        System.out.println("Account not Found!");
                    }
                    break;
                
                case 5:
                    System.out.println("Thank you for banking with us!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        } finally {
            System.out.println("Transaction completed.");
            Transactionsutils.printLine();

        }
    }
}
