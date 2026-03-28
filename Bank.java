public class Bank {

    public static String bankName = "FET National Bank";
    public static int totalAccounts = 0;

    public static final double INTEREST_RATE = 5.0;

    public static void showBankDetails() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Total Accounts: " + totalAccounts);
    }
}