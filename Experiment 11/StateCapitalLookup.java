import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StateCapitalLookup {
    public static void main(String[] args) {
        // Create the map and store 10 state-capital pairs
        Map<String, String> stateCapitals = new HashMap<>();
        stateCapitals.put("Bihar", "Patna");
        stateCapitals.put("Gujarat", "Gandhinagar");
        stateCapitals.put("Uttar Pradesh", "Lucknow");
        stateCapitals.put("Rajastha", "Jaipur");
        stateCapitals.put("Tamil Nadu", "Chennai");
        stateCapitals.put("Karnataka", "Banglore");
        stateCapitals.put("Maharastra", "Mumbai");
        stateCapitals.put("West Bengal", "Kolkata");
        stateCapitals.put("Jammu Kashmir", "Srinagar");
        stateCapitals.put("Haryana", "chandigarh");

        // Create scanner for user input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a Indian state: ");
        String inputState = scanner.nextLine().trim();

        // Check and display the capital
        if (stateCapitals.containsKey(inputState)) {
            String capital = stateCapitals.get(inputState);
            System.out.println("The capital of " + inputState + " is " + capital + ".");
        } else {
            System.out.println("State not found in the list.");
        }

        scanner.close();
    }
}
