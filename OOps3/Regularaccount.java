

public class Regularaccount extends User implements BankInterface {
    static final double MIN_BALANCE=1612;

    Regularaccount(String name,double initialDeposit){
        super(name,initialDeposit);
    }
    @Override
    public void createAccount(String name,double initialDeposit) {
        
    }
    @Override
    public void deposit(double amount) {
        setBalance(getBalance()+amount);
        System.out.println("Deposit successfull. New Balance: Rs."+getBalance());
        
    }
    @Override
    public void withdraw(double amount)throws Exception {
            if(getBalance()-amount<MIN_BALANCE){
                throw new Exception("Insufficient balance!");
            }
            else{
                setBalance(getBalance()-amount);
                System.out.println("Withdraw successful. New Balance: Rs."+getBalance());
            }
    }
    @Override
    public void displayDetails() {
        System.out.println("Balance for "+getAccountHolderName()+" ("+getAccountNumber()+"): Rs."+getBalance());
}
}
