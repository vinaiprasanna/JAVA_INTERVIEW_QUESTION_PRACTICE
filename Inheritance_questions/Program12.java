class BankAccount{
    int acc_no;
    double balance;

    public BankAccount(int acc_no,double balance) {
        this.acc_no=acc_no;
        this.balance=balance;
    }
    
    void withdraw(double amount){

    }
}
class SavingaAccount extends BankAccount{
    double min_bal=5000.0;

    public SavingaAccount(int acc_no,double balance) {
        super(acc_no,balance);
    }
    
    void withdraw(double amount){
        if((balance - amount)<min_bal){
            System.out.println("Sorry can't withdraw");
            return;
        }else{
            System.out.println("transaction of your rupees "+amount+"is successfull");
            System.out.println("Your new balance is"+ (balance-amount));
        }
    }
}
class CurrentAccount extends BankAccount{
    double overdraft=50000;
    public CurrentAccount(int acc_no,double balance) {
        super(acc_no,balance);
    }
    void withdraw(double amount){
        double total = balance+overdraft;
        if(total < amount){
            System.out.println("Sorry broo.... can't withdraw");
            return;
        }else{
            if(amount > balance){
                overdraft = overdraft + (balance-amount);
                System.out.println("transaction successfull");
                System.out.println("your new balance is"+(balance-amount));
                System.out.println("Overdraft"+overdraft);
            }else{
                System.out.println("transaction successfull");
                System.out.println("your new balance is"+(balance-amount));
                balance-=amount;
            }
        }

    }
    
}
class SeniorCitizenAccount extends BankAccount{
    double min_bal=7000.0;

    public SeniorCitizenAccount(int acc_no,double balance) {
        super(acc_no,balance);
    }
    
    void withdraw(double amount){
        if((balance - amount)<min_bal){
            System.out.println("Sorry can't withdraw");
            return;
        }else{
            System.out.println("transaction of your rupees "+amount+"is successfull");
            System.out.println("Your new balance is"+ (balance-amount));
        }
    }
}
public class Program12 {
    public static void main(String[] args) {
        BankAccount a1 = new SavingaAccount(1234,100000);
        BankAccount a2 = new CurrentAccount(12345,5000);
        BankAccount a3 = new SeniorCitizenAccount(123456, 34555);
        a1.withdraw(10000);
        a2.withdraw(54000);
        a3.withdraw(12000);
    }
}
