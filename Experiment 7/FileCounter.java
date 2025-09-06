import java.io.*;

public class FileCounter {

    public static void main(String[] args) {
        // Check if a file name was passed as an argument
        if (args.length != 1) {
            System.out.println("Usage: java FileCounter <filename>");
            return;
        }

        String filename = args[0];
        
        // Call the method to count characters, words, and lines
        countFileContent(filename);
    }

    // Method to count characters, words, and lines in the file
    public static void countFileContent(String filename) {
        File file = new File(filename);
        
        int characterCount = 0;
        int wordCount = 0;
        int lineCount = 0;

        // Read the file line by line
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            
            while ((line = reader.readLine()) != null) {
                lineCount++;  // Increment line count
                
                // Count characters in the line
                characterCount += line.length();
                
                // Split the line into words based on whitespace and count words
                String[] words = line.split("\\s+");
                wordCount += words.length;
            }

            // Print the results
            System.out.println("Number of lines: " + lineCount);
            System.out.println("Number of words: " + wordCount);
            System.out.println("Number of characters: " + characterCount);
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }
}
