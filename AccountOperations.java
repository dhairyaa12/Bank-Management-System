public class AccountOperations {

    public void deposit(BankAccount account, double amount) {
        account.setBalance(account.getBalance() + amount);
        System.out.println("Amount Deposited: " + amount);
    }

    // Method Overloading
    public void deposit(BankAccount account, int amount) {
        account.setBalance(account.getBalance() + amount);
        System.out.println("Amount Deposited (int): " + amount);
    }

    public void withdraw(BankAccount account, double amount) {
        if (amount <= account.getBalance()) {
            account.setBalance(account.getBalance() - amount);
            System.out.println("Amount Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void calculateInterest(BankAccount account) {
        double interest = account.getBalance() * Bank.INTEREST_RATE / 100;
        account.setBalance(account.getBalance() + interest);
        System.out.println("Interest Added: " + interest);
    }

    public void displayAccount(BankAccount account) {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Balance: " + account.getBalance());
    }
}