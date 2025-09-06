import java.util.Random;

public class OddParityMatrix {
    public static void main(String[] args) {
        int size = 6;
        int[][] matrix = new int[size][size];

        generateOddParityMatrix(matrix, size);
        displayMatrix(matrix, size);
        verifyOddParity(matrix, size);
    }

    // Generates a 6x6 matrix ensuring each row and column has an odd number of 1s
    public static void generateOddParityMatrix(int[][] matrix, int size) {
        Random rand = new Random();

        // Generate rows with odd parity
        for (int i = 0; i < size; i++) {
            int onesCount = 0;

            // Fill row with random 0s and 1s
            for (int j = 0; j < size - 1; j++) {
                matrix[i][j] = rand.nextInt(2); // Random 0 or 1
                onesCount += matrix[i][j];
            }

            // Ensure odd number of 1s in the row
            matrix[i][size - 1] = (onesCount % 2 == 0) ? 1 : 0;
        }

        // Adjust columns to maintain odd parity
        for (int j = 0; j < size; j++) {
            int onesCount = 0;

            for (int i = 0; i < size; i++) {
                onesCount += matrix[i][j];
            }

            // If column has even number of 1s, flip the last element
            if (onesCount % 2 == 0) {
                matrix[size - 1][j] = (matrix[size - 1][j] == 0) ? 1 : 0;
            }
        }
    }

    // Displays the matrix
    public static void displayMatrix(int[][] matrix, int size) {
        System.out.println("Generated 6x6 Matrix:");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Verifies if each row and column has an odd number of 1s
    public static void verifyOddParity(int[][] matrix, int size) {
        boolean isValid = true;

        // Check rows
        for (int i = 0; i < size; i++) {
            int onesCount = 0;
            for (int j = 0; j < size; j++) {
                onesCount += matrix[i][j];
            }
            if (onesCount % 2 == 0) {
                System.out.println("Row " + i + " does not have an odd number of 1s.");
                isValid = false;
            }
        }

        // Check columns
        for (int j = 0; j < size; j++) {
            int onesCount = 0;
            for (int i = 0; i < size; i++) {
                onesCount += matrix[i][j];
            }
            if (onesCount % 2 == 0) {
                System.out.println("Column " + j + " does not have an odd number of 1s.");
                isValid = false;
            }
        }

        if (isValid) {
            System.out.println("Matrix satisfies the odd parity condition.");
        } else {
            System.out.println("Matrix does not satisfy the odd parity condition.");
        }
    }
}
