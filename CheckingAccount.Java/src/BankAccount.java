class BankAccount {

    private String firstName;
    private String lastName;
    private int accountID;
    protected double balance;   // protected so subclasses can access it

    // Constructor initializes balance to zero
    public BankAccount() {
        this.balance = 0.0;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit must be greater than zero.");
            return;
        }
        balance += amount;
    }

    // Withdrawal method
    public void withdrawal(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal must be greater than zero.");
            return;
        }
        balance -= amount;
    }

    // Setters
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setAccountID(int accountID) { this.accountID = accountID; }

    // Getters
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getAccountID() { return accountID; }
    public double getBalance() { return balance; }

    // Account summary
    public void accountSummary() {
        System.out.println("----- Account Summary -----");
        System.out.println("Account Holder: " + firstName + " " + lastName);
        System.out.println("Account ID: " + accountID);
        System.out.printf("Current Balance: $%.2f%n", balance);
        System.out.println("---------------------------");
    }
}

class CheckingAccount extends BankAccount {

    private double interestRate;

    public CheckingAccount(double interestRate) {
        super();
        this.interestRate = interestRate;
    }

    // Overdraft withdrawal with $30 fee
    public void processWithdrawal(double amount) {
        System.out.println("\nAttempting withdrawal: $" + amount);

        if (amount <= 0) {
            System.out.println("Withdrawal must be greater than zero.");
            return;
        }

        double projected = balance - amount;

        if (projected < 0) {
            System.out.println("** Overdraft detected. Applying $30 fee. **");
            projected -= 30;
        }

        balance = projected;

        System.out.printf("Updated Balance: $%.2f%n", balance);
    }

    public void displayAccount() {
        accountSummary();
        System.out.printf("Interest Rate: %.2f%%%n", interestRate);
    }
}

