class BankAccount{
    String acc_no;
    String name;
    double balance;

    public BankAccount(String acc_no,String name,double balance) {
        this.acc_no=acc_no;
        this.name=name;
        this.balance=balance;
    }
    
}
class SavingsAccount extends BankAccount{
    double interest;
    double min_bal;

    public SavingsAccount(String acc_no,String name,double balance,double interest,double min_bal) {
        super(acc_no,name,balance);
        this.interest=interest;
        this.min_bal=min_bal;
    }
    void interst(){
        balance = balance*interest;
        System.out.println("your new balance after intrest of "+interest+" "+balance);
    }
    void withdraw(double amount){
        if(amount > balance && (amount-balance)<min_bal){
            System.out.println("Sorry Bro..........");
        }else{
            balance=balance-amount;
            System.out.println("Your Transaction Successfulll........");
            System.out.println("Your New balance:"+balance);
        }
    }
    
}
public class Program3 {
    public static void main(String[] args){
        SavingsAccount sa = new SavingsAccount("123456","vinai",10000.0,0.20,1000);
        sa.withdraw(2000);
    }
}
