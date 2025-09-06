// Custom exception class
class ZeroArgumentException extends Exception {
    public ZeroArgumentException(String message) {
        super(message);
    }
}

public class CommandLineCheck {

    public static void main(String[] args) {
        try {
            // Check if argument is provided
            if (args.length == 0) {
                System.out.println("Please provide at least one argument.");
                return;
            }

            // Parse first argument to integer
            int firstArg = Integer.parseInt(args[0]);

            // Throw custom exception if it's 0
            if (firstArg == 0) {
                throw new ZeroArgumentException("First command-line argument cannot be zero.");
            }

            System.out.println("First argument is valid: " + firstArg);
        } catch (ZeroArgumentException e) {
            System.out.println("Custom Exception Caught: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format: " + e.getMessage());
        }
    }
}
