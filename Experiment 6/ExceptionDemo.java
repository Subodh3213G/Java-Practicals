import java.util.Scanner;

// Custom Exception
class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}

public class ExceptionDemo {

    // Method demonstrating 'throws' and 'throw'
    public static int divide(int a, int b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return a / b;
    }

    // Method that throws custom exception
    public static void checkPositive(int number) throws NegativeNumberException {
        if (number < 0) {
            throw new NegativeNumberException("Negative numbers are not allowed.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // First try block
            System.out.print("Enter numerator: ");
            int num = scanner.nextInt();

            System.out.print("Enter denominator: ");
            int denom = scanner.nextInt();

            int result = divide(num, denom); // May throw ArithmeticException
            System.out.println("Result = " + result);

        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }

        try {
            // Second try block
            System.out.print("Enter a number to check if it's positive: ");
            int input = scanner.nextInt();
            checkPositive(input); // May throw NegativeNumberException
            System.out.println("The number is positive.");

        } catch (NegativeNumberException e) {
            System.out.println("Caught Custom Exception: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Caught General Exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed (for cleanup or closing resources).");
        }

        System.out.println("Program continues normally after exception handling.");
    }
}
