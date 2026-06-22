public class TestBankAccount {

    public static void main(String[] args) {

        CheckingAccount account = new CheckingAccount(2.5);

        account.setFirstName("Hunter");
        account.setLastName("Santistevan");
        account.setAccountID(12345);

        account.deposit(200);
        account.deposit(150);

        System.out.println("\n--- Initial Account State ---");
        account.displayAccount();

        System.out.println("\n--- Standard Withdrawal Test ---");
        account.processWithdrawal(100);

        System.out.println("\n--- Overdraft Test ---");
        account.processWithdrawal(400);

        System.out.println("\n--- Final Account State ---");
        account.displayAccount();
    }
}
