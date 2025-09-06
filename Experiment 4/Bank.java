import java.util.Scanner;
/* 
Name          :- Raj Hasmukhbhai Patel  
Enrollment No :- 230180107048 
Sem           :- 4 
Experiment No :- 4 
Questione No  :- 2
*/
class BankAccount {
    protected String accountHolder;
    protected double balance;

    
    public void openAccount(String name, double initialDeposit) {
        this.accountHolder = name;
        this.balance = initialDeposit;
        System.out.println("Account opened successfully for " + accountHolder);
    }

    
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

   
    public void checkBalance() {
        System.out.println("Balance: " + balance);
    }

   
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

   
    public void calInterest() {
        System.out.println("Interest calculation is specific to the account type.");
    }
}


class SavingAccount extends BankAccount {
    private final double interestRate = 4.0; 

    @Override
    public void calInterest() {
        double interest = (balance * interestRate) / 100;
        balance += interest;
        System.out.println("Interest Added: " + interest);
    }
}


class FixedDepositAccount extends BankAccount {
    private final double interestRate = 6.5; 
    private int tenure; 

    public void openAccount(String name, double initialDeposit, int tenure) {
        super.openAccount(name, initialDeposit);
        this.tenure = tenure;
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Withdrawals are not allowed in Fixed Deposit Account before maturity.");
    }

    @Override
    public void calInterest() {
        double interest = (balance * interestRate * tenure) / 100;
        balance += interest;
        System.out.println("Interest Added for " + tenure + " years: " + interest);
    }
}


public class Bank {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        SavingAccount savings = new SavingAccount();
        savings.openAccount("Alice", 1000);
        savings.deposit(500);
        savings.calInterest();
        savings.checkBalance();
        savings.withdraw(200);
        savings.checkBalance();

        System.out.println("\n-----------------------------\n");

       
        FixedDepositAccount fixedDeposit = new FixedDepositAccount();
        fixedDeposit.openAccount("Bob", 5000, 3);
        fixedDeposit.calInterest();
        fixedDeposit.checkBalance();
        fixedDeposit.withdraw(1000); 

        scanner.close();
    }
}
