import java.io.*;
import java.util.Scanner;

public class Practical7_1 {

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java Practical7_1 <string-to-remove> <filename>");
            return;
        }

        String stringToRemove = args[0];
        String filename = args[1];

        // Call the method to remove occurrences of the specified string
        removeStringFromFile(stringToRemove, filename);
    }

    // Method to remove all occurrences of the string from the file
    public static void removeStringFromFile(String stringToRemove, String filename) {
        File file = new File(filename);
        StringBuilder fileContent = new StringBuilder();

        // Read the file
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Replace occurrences of the string with an empty string
                fileContent.append(line.replace(stringToRemove, "")).append(System.lineSeparator());
            }

        } catch (IOException e) {
            System.out.println("Error reading the file: " + e.getMessage());
            return;
        }

        // Write the modified content back to the file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(fileContent.toString());
            System.out.println("Successfully removed all occurrences of \"" + stringToRemove + "\" from the file.");
        } catch (IOException e) {
            System.out.println("Error writing to the file: " + e.getMessage());
        }
    }
}
