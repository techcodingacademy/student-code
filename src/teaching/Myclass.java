package teaching;

public class Myclass {
    public static void main(String[] args){
        Customer customer = new Customer("Mark",30,1234566);
        Account brandonAccount = new Account(1234566,"Brandon",0.0);
        Account RobertAccount = new Account(1234589,"Robert",0.0);
        brandonAccount.deposit(500.50);
        brandonAccount.showBalance();
        brandonAccount.withdraw(150);
        brandonAccount.showBalance();
        customer.showCustomerInfo();
    }
}
