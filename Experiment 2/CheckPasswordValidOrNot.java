import java.util.Scanner;

class Check {
    void checkValid(String pass) {
        int digitCount = 0;
        boolean hasSpecialChar = false;

        if (pass.length() < 8) {
            System.out.println("!! Password must be at least 8 characters. !!");
        }

        for (char ch : pass.toCharArray()) {
            if (!Character.isLetterOrDigit(ch)) {
                hasSpecialChar = true;
            }
            if (Character.isDigit(ch)) {
                digitCount++;
            }
        }

        if (digitCount < 2) {
            System.out.println("!! Use at least two digits. !!");
        }
        if (hasSpecialChar) {
            System.out.println("!! Special characters are not allowed. !!");
        }

        if (pass.length() >= 8 && digitCount >= 2 && !hasSpecialChar) {
            System.out.println("Password is valid.");
        } else {
            System.out.println("Password is invalid.");
        }
    }
}

public class CheckPasswordValidOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Password: ");
        String password = sc.nextLine();
        sc.close();

        new Check().checkValid(password);
    }
}
