package org.hawksoft.j21.examples;

/**
 * Demonstrates custom exceptions in Java.
 * This example covers creating and using both checked and unchecked custom exceptions.
 */
public class CustomExceptionDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("12345", 1000.0);

        try {
            // Try to withdraw more than the balance
            account.withdraw(1500.0);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Deficit: $" + e.getDeficit());
        }

        try {
            // Try to withdraw a negative amount
            account.withdraw(-100.0);
        } catch (InvalidAmountException | InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// Custom checked exception
class InsufficientFundsException extends Exception {
    private double deficit;

    public InsufficientFundsException(String message, double deficit) {
        super(message);
        this.deficit = deficit;
    }

    public double getDeficit() {
        return deficit;
    }
}

// Custom runtime (unchecked) exception
class InvalidAmountException extends RuntimeException {
    public InvalidAmountException(String message) {
        super(message);
    }
}

class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    // Method that throws custom exceptions
    public void withdraw(double amount) throws InsufficientFundsException {
        // Check for invalid amount (unchecked exception)
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be positive");
        }

        // Check for insufficient funds (checked exception)
        if (amount > balance) {
            double deficit = amount - balance;
            throw new InsufficientFundsException(
                "Insufficient funds for account " + accountNumber, deficit);
        }

        // Process withdrawal
        balance -= amount;
        System.out.println("Withdrew $" + amount + ". New balance: $" + balance);
    }
}
