package labprograms.Experiment_3;

class BankAccount {

    // Private Fields
    private String accountHolder;
    private double balance;

    // Constructor
    BankAccount(String name, double balance) {
        accountHolder = name;

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }

    // Getter for account holder
    public String getAccountHolder() {
        return accountHolder;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Setter for account holder
    public void setAccountHolder(String name) {
        accountHolder = name;
    }

    // Setter for balance
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid balance! Balance cannot be negative.");
        }
    }

    // Deposit Method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw Method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn successfully.");
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }
}

// Driver Class
public class BankAccountDemo {

    public static void main(String[] args) {

        BankAccount account = new BankAccount("Meghana", 5000);

        System.out.println("ACCOUNT DETAILS");
        System.out.println("----------------------");

        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.println("Initial Balance: " + account.getBalance());

        // Test Case 1: Valid deposit
        System.out.println("\nTest Case 1: Valid Deposit");
        account.deposit(1000);
        System.out.println("Balance: " + account.getBalance());

        // Test Case 2: Valid withdrawal
        System.out.println("\nTest Case 2: Valid Withdrawal");
        account.withdraw(2000);
        System.out.println("Balance: " + account.getBalance());

        // Test Case 3: Negative balance
        System.out.println("\nTest Case 3: Negative Balance");
        account.setBalance(-500);
        System.out.println("Balance: " + account.getBalance());

        // Test Case 4: Excess withdrawal
        System.out.println("\nTest Case 4: Excess Withdrawal");
        account.withdraw(10000);
        System.out.println("Balance: " + account.getBalance());

        // Test Case 5: Invalid deposit
        System.out.println("\nTest Case 5: Negative Deposit");
        account.deposit(-500);
        System.out.println("Balance: " + account.getBalance());
    }
}

