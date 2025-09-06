import java.io.*;
import java.util.*;

public class Practical7 {

    public static void main(String[] args) {
        String filename = "Practical7.txt";

        // Step 1: Create the file and write 100 random integers to it
        createAndWriteToFile(filename);

        // Step 2: Read the data back from the file and display in increasing order
        readAndSortFromFile(filename);
    }

    // Method to create the file and write 100 random integers to it
    public static void createAndWriteToFile(String filename) {
        File file = new File(filename);

        // Create the file if it does not exist
        try {
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists.");
            }

            // Write 100 random integers to the file
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                Random random = new Random();
                for (int i = 0; i < 100; i++) {
                    writer.write(random.nextInt(1000) + " "); // Random integers between 0 and 999
                }
                System.out.println("100 random integers have been written to the file.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }
    }

    // Method to read the data from the file, sort the integers, and display them
    public static void readAndSortFromFile(String filename) {
        List<Integer> integers = new ArrayList<>();

        // Read the integers from the file
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] numbers = line.split("\\s+");
                for (String number : numbers) {
                    integers.add(Integer.parseInt(number));  // Convert to integer and add to list
                }
            }
            System.out.println("Data read from the file.");

            // Sort the integers in increasing order
            Collections.sort(integers);

            // Display the sorted integers
            System.out.println("Sorted integers in increasing order:");
            for (int num : integers) {
                System.out.print(num + " ");
            }
            System.out.println(); // For a newline after output
        } catch (IOException e) {
            System.out.println("An error occurred while reading from the file.");
            e.printStackTrace();
        }
    }
}
