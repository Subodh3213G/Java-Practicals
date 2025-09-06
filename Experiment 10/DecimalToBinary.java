public class DecimalToBinary {

    // Recursive method to convert decimal to binary
    public static String dec2Bin(int value) {
        if (value == 0) {
            return "0";
        } else if (value == 1) {
            return "1";
        } else {
            return dec2Bin(value / 2) + (value % 2);
        }
    }

    // Test program
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int decimal = scanner.nextInt();

        String binary = dec2Bin(decimal);
        System.out.println("Binary equivalent: " + binary);

        scanner.close();
    }
}
