package teaching;

public class Account {
    int accountNumber;
    String ownerName;
    Double balance;

    public Account(int accountNumber,String ownerName,Double balance){
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }
    public void  deposit(double amount){
       balance = balance + amount;
    }
    public void  withdraw(double amount){
        balance = balance - amount;
    }

    public  void showBalance(){
        System.out.println("This is account balance:" + balance);
    }
}

