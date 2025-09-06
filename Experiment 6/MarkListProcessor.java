// Custom Exception Class
class IllegalMarkException extends Exception {
    public IllegalMarkException(String message) {
        super(message);
    }
}

// Main Class
public class MarkListProcessor {

    // Method to check and print result based on marks
    public static void checkResult(String regNo, int mark) throws IllegalMarkException {
        if (mark < 0) {
            throw new IllegalMarkException("Illegal Mark");
        }

        System.out.println("Reg No: " + regNo + ", Mark: " + mark);
        if (mark >= 40) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
    }

    public static void main(String[] args) {
        // Sample data: reg. numbers and marks
        String[] regNos = {"2023A001", "2023A002", "2023A003", "2023A004"};
        int[] marks = {85, 32, -10, 50};  // Includes an illegal mark (-10)

        for (int i = 0; i < regNos.length; i++) {
            try {
                checkResult(regNos[i], marks[i]);
            } catch (IllegalMarkException e) {
                System.out.println("Reg No: " + regNos[i] + " - Exception Caught: " + e.getMessage());
            }

            System.out.println("------------------------------");
        }
    }
}
