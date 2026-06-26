import java.util.Scanner;
public class Main {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter account holdeer name : ");
        String name = sc.nextLine();
        System.out.println("Enter initial deposit: ");
        double initialBalance = sc.nextDouble();
        BankAccount account = new BankAccount(name, initialBalance);
        System.out.println("\n Account created successfully for " + name + "!");
        boolean running = true;
        while(running){
            System.out.println("\n=======Bank Menu========");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.println("Choose: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter deposit amount: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    
                    break;

                    case 2:
                        System.out.println("Enter withdraw amount: ");
                        double wit = sc.nextDouble();
                        account.withdraw(wit);
                        break;

                        case 3: 
                        account.checkBalance();
                        break;

                        case 4:
                            System.out.println("Thank you for banking with us!");
                            running = false;
                            break;

            
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
        sc.close();
    }
}