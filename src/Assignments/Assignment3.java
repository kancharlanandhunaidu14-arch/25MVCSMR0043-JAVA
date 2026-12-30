package Assignments;

class BankAccount {
    private String accountHolder;
    private double balance;

    // Constructor
    BankAccount(String name, double amount) {
        accountHolder = name;

        if (amount >= 0) {
            balance = amount;
        } else {
            balance = 0;
        }
    }

    // Getter for account holder
    public String getAccountHolder() {
        return accountHolder;
    }

    // Setter for account holder
    public void setAccountHolder(String name) {
        accountHolder = name;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Setter for balance
    public void setBalance(double amount) {
        if (amount >= 0) {
            balance = amount;
        } else {
            System.out.println("Error: Balance cannot be negative!");
        }
    }

    // Display account details
    public void display() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class Assignment3 {
    public static void main(String[] args) {

        // Creating BankAccount object
        BankAccount account = new BankAccount("Nandhu", 50000);

        System.out.println("Initial Account Details:");
        account.display();

        // Testing valid balance
        System.out.println("\nUpdating balance to 8000:");
        account.setBalance(8000);
        System.out.println("Balance: " + account.getBalance());

        // Testing negative balance
        System.out.println("\nTrying to set negative balance:");
        account.setBalance(-2000);
        System.out.println("Balance: " + account.getBalance());

        // Testing direct access
        // account.balance = -5000;
        // This produces a compilation error because balance is private.

        System.out.println("\nFinal Account Details:");
        account.display();
    }
}

