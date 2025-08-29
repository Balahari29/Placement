

public class PremiumAccount extends Regularaccount {

    PremiumAccount(String name, double initialDeposit) {
        super(name,initialDeposit);
    }

    @Override
    public void withdraw(double amount) throws Exception{
            if(amount>getBalance()){
                throw new Exception("Insufficient Balance!");
            }
            else{
                setBalance(getBalance()-amount);
                if(getBalance()<MIN_BALANCE){
                    System.out.println("You Have minimum balance!!");
                }
                else{
                    System.out.println("Withdraw successful. New Balance: Rs."+getBalance());
                }
            }        
    }

    public void getBonus(){
        System.out.println("Bonus Credited: Rs.187");
        setBalance(getBalance()+187);
    }
}
