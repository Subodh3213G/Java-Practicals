public class AverageCalculator {

    // Method to calculate average of string numbers
    public static double average(String[] numbers) throws NullPointerException, NumberFormatException {
        double sum = 0.0;

        for (String str : numbers) {
            if (str == null) {
                throw new NullPointerException("Array contains a null element.");
            }

            double value = Double.parseDouble(str); // May throw NumberFormatException
            sum += value;
        }

        return sum / numbers.length;
    }

    public static void main(String[] args) {
        // Sample test case
        String[] data = {"10.5", "20.0", "30", null}; // Includes a null to trigger exception

        try {
            double result = average(data);
            System.out.println("Average: " + result);
        } catch (NullPointerException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Exception Caught: Invalid number format - " + e.getMessage());
        }

        System.out.println("Program ends.");
    }
}
