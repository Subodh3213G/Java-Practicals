// Custom Exception for Insufficient Funds
class NotSufficientFundException extends Exception {
    public NotSufficientFundException(String message) {
        super(message);
    }
}

// BankAccount class to manage balance
class BankAccount {
    private double balance;

    public BankAccount(double initialDeposit) {
        balance = initialDeposit;
        System.out.println("Account created with balance: Rs " + balance);
    }

    // Method to withdraw money
    public void withdraw(double amount) throws NotSufficientFundException {
        if (amount > balance) {
            throw new NotSufficientFundException("Not Sufficient Fund! Available balance: Rs " + balance);
        }
        balance -= amount;
        System.out.println("Withdrawn: Rs " + amount + ", Remaining balance: Rs " + balance);
    }
}

// Main class
public class BankingApplication {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000.00); // Initial deposit of Rs 1000.00

        try {
            account.withdraw(400.00); // Valid
            account.withdraw(300.00); // Valid
            account.withdraw(500.00); // Will throw exception
        } catch (NotSufficientFundException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        }

        System.out.println("Transaction complete.");
    }
}
