import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("===== BANK MANAGEMENT SYSTEM =====");
            
            System.out.print("Enter Account Number: ");
            int accNo = sc.nextInt();
            sc.nextLine();
            
            System.out.print("Enter Account Holder Name: ");
            String name = sc.nextLine();
            
            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();
            
            BankAccount account = new BankAccount(accNo, name, balance);
            AccountOperations operations = new AccountOperations();
            
            int choice;
            
            do {
                System.out.println("\n1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Calculate Interest");
                System.out.println("4. Display Account");
                System.out.println("5. Bank Details");
                System.out.println("6. Exit");
                
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                
                switch (choice) {
                    
                    case 1 -> {
                        System.out.print("Enter amount to deposit: ");
                        double dep = sc.nextDouble();
                        operations.deposit(account, dep);
                    }
                    
                    case 2 -> {
                        System.out.print("Enter amount to withdraw: ");
                        double wd = sc.nextDouble();
                        operations.withdraw(account, wd);
                    }
                    
                    case 3 -> operations.calculateInterest(account);
                    
                    case 4 -> operations.displayAccount(account);
                    
                    case 5 -> Bank.showBankDetails();
                    
                    case 6 -> System.out.println("Thank You!");
                    
                    default -> System.out.println("Invalid Choice!");
                }
                
            } while (choice != 6);
        }
    }
}