import java.util.*;
/* 
Name          :- Raj Hasmukhbhai Patel  
Enrollment No :- 230180107048 
Sem           :- 4 
Experiment No :- 3 
Questione No  :- 7
*/
class Account {
    private int accountId;
    private String name;
    private double balance;

    public void setAccount(int accountId, String name, double balance) {
        this.accountId = accountId;
        this.name = name;
        this.balance = balance;
    }

    public void display() {
        System.out.println("Account ID: " + accountId);
        System.out.println("Name: " + name);
        System.out.println("Balance:" + balance);
        System.out.println();
    }
    public boolean search(int accId) {
        if (this.accountId == accId) {
            display();
            return true;
        }
        return false;
    }
}

public class UsersAccount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        Account accounts[] = new Account[5];

        
        accounts[0] = new Account();
        accounts[0].setAccount(101, "Alice", 5000.0);
        
        accounts[1] = new Account();
        accounts[1].setAccount(102, "Bob", 7000.0);
        
        accounts[2] = new Account();
        accounts[2].setAccount(103, "Charlie", 6000.0);
        
        accounts[3] = new Account();
        accounts[3].setAccount(104, "David", 8000.0);
        
        accounts[4] = new Account();
        accounts[4].setAccount(105, "Emma", 9000.0);

       
        System.out.println("All Accounts:");
        for (Account acc : accounts) {
            acc.display();
        }

        System.out.print("Enter Account ID to search: ");
        int searchId = scanner.nextInt();
        boolean found = false;

        for (Account acc : accounts) {
            if (acc.search(searchId)) {
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Account not found.");
        }

        scanner.close();
    }
}
