public class BankAccount {
    private String ownername;
    private double balance;
    
    public BankAccount(String name,double balance){
        this.ownername = name;
        double initialBalance = 0;
        this.balance = initialBalance;

    }
    public void deposit(double amount){
        if (amount<=0){
            System.out.println("Invalid amount");
            return;
        }
        balance += amount;
        System.out.println("Deposited: " + amount);
    }
public void withdraw(double amount){
    if(amount<=0){
        System.out.println("Invalid amount!");

    }
    else if (amount>balance){
        System.out.println("Insufficient balance");
    }
    else {
        balance -= amount;
        System.out.println("Withdrawn  " + amount);
    }
}
public void checkBalance(){
    System.out.println("Account Owner: " + ownername);
    System.out.println("Current Balance: " + balance);
}
public String getOwnername(){
    return ownername;
}

}