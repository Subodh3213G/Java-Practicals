// Custom Exception Class
class DivideByZeroException extends Exception {
    public DivideByZeroException(String message) {
        super(message);
    }
}

// Main Class
public class DivideByZeroDemo {
    // Method to perform division
    public static int divide(int a, int b) throws DivideByZeroException {
        if (b == 0) {
            throw new DivideByZeroException("Error: Division by zero is not allowed.");
        }
        return a / b;
    }

    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 0; // Deliberately setting divisor to 0 to trigger exception

        try {
            int result = divide(num1, num2);
            System.out.println("Result: " + result);
        } catch (DivideByZeroException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }

        System.out.println("Program continues after handling the exception.");
    }
}
