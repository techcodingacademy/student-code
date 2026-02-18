package teaching;

public class Customer {

    String name;
    int age;
    int account;

    public Customer(String name,int age,int account){
        this.name = name;
        this.age = age;
        this.account = account;
    }
    public void  showCustomerInfo(){
        System.out.println("===============Start============");
        System.out.println("Customer Name: " + name + ", Customer Age: " + age + ", Customer Account: " + account);
    }
}
