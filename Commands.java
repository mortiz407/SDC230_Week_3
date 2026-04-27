/*Name: Manuel Ortiz
 *Date: 04/26/2026
 *Assignment: 3.2 Project: Software Design and Control Statements
 *Description: Commands.java
 *This is where all the actual math happens.
 *Addition, subtraction, multiplication, and division all live here.
 *AVG, MAX, and MIN are also handled here.
 *Memory functions live in Memory.java
 */
 
import java.text.DecimalFormat;
 
public class Commands {
 
    // Create a DecimalFormat object to format results to 4 decimal places and trim trailing zeros
    static DecimalFormat df = new DecimalFormat("0.####");
 
    // This method takes a string expression and performs the corresponding math operation
    public static void handleExpression(String input) {
 
        // Check which operator the user typed and run the matching operation
        if (input.contains("+")) {
            String[] parts = input.split("\\+");
            if (parts.length == 2) {
                double num1 = Double.parseDouble(parts[0].trim());
                double num2 = Double.parseDouble(parts[1].trim());
                addition(num1, num2);
            } else {
                System.out.println();
                System.out.println("=============================================================================");
                System.out.println("           [ERROR] Incomplete formula. Try something like  1 + 2             ");
                System.out.println("=============================================================================");
                System.out.println();
            }
 
        } else if (input.contains("*")) {
            String[] parts = input.split("\\*");
            if (parts.length == 2) {
                double num1 = Double.parseDouble(parts[0].trim());
                double num2 = Double.parseDouble(parts[1].trim());
                multiplication(num1, num2);
            } else {
                System.out.println();
                System.out.println("=============================================================================");
                System.out.println("           [ERROR] Incomplete formula. Try something like  1 * 2             ");
                System.out.println("=============================================================================");
                System.out.println();
            }
 
        } else if (input.contains("/")) {
            String[] parts = input.split("/");
            if (parts.length == 2) {
                double num1 = Double.parseDouble(parts[0].trim());
                double num2 = Double.parseDouble(parts[1].trim());
                division(num1, num2);
            } else {
                System.out.println();
                System.out.println("=============================================================================");
                System.out.println("           [ERROR] Incomplete formula. Try something like  1 / 2             ");
                System.out.println("=============================================================================");
                System.out.println();
            }
 
        } else if (input.contains("-")) {
            // Subtraction is checked last because negative numbers also have a dash
            String[] parts = input.split("-");
            if (parts.length == 2) {
                double num1 = Double.parseDouble(parts[0].trim());
                double num2 = Double.parseDouble(parts[1].trim());
                subtraction(num1, num2);
            } else {
                System.out.println();
                System.out.println("=============================================================================");
                System.out.println("           [ERROR] Incomplete formula. Try something like  1 - 2             ");
                System.out.println("=============================================================================");
                System.out.println();
            }
 
        } else {
            // If no valid operator was found print an error
            System.out.println();
            System.out.println("=============================================================================");
            System.out.println("                   [ERROR] I could not understand that formula.              ");
            System.out.println("                   Try something like  1 + 2  or  1.5 / 2.5                  ");
            System.out.println("=============================================================================");
            System.out.println();
        }
    }
 
    // This method handles AVG MAX and MIN commands
    // Example: user types AVG 10 20 30
    // This is called from Menu.java separately from handleExpression
    public static void handleMultiValue(String input) {
 
        // Convert to uppercase so avg Avg AVG all work the same
        String formatInput = input.trim().toUpperCase();
 
        // Split the input by spaces
        // "AVG 10 20 30" becomes ["AVG", "10", "20", "30"]
        String[] parts = formatInput.split(" ");
 
        // Make sure the user typed at least one number after the keyword
        if (parts.length < 2) {
            System.out.println();
            System.out.println(" [ERROR] You need to enter at least one number.");
            System.out.println(" Example:  AVG 10 20 30");
            System.out.println();
            return;
        }
 
        // Convert the numbers from strings into doubles and store them in an array
        // We start at index 1 to skip the keyword
        double[] arr = new double[parts.length - 1];
        for (int i = 1; i < parts.length; i++) {
            arr[i - 1] = Double.parseDouble(parts[i]);
        }
 
        // Call the right method based on what the user typed
        if (formatInput.startsWith("AVG")) {
            System.out.println();
            System.out.println(" Average: " + df.format(avgVal(arr)));
            System.out.println();
 
        } else if (formatInput.startsWith("MAX")) {
            System.out.println();
            System.out.println(" Maximum: " + df.format(maxVal(arr)));
            System.out.println();
 
        } else if (formatInput.startsWith("MIN")) {
            System.out.println();
            System.out.println(" Minimum: " + df.format(minVal(arr)));
            System.out.println();
        }
    }
 
    // Adds two numbers together and displays the result
    public static void addition(double num1, double num2) {
        double result = num1 + num2;
        displayResult(num1, "+", num2, result);
    }
 
    // Subtracts num2 from num1 and displays the result
    public static void subtraction(double num1, double num2) {
        double result = num1 - num2;
        displayResult(num1, "-", num2, result);
    }
 
    // Multiplies two numbers and displays the result
    public static void multiplication(double num1, double num2) {
        double result = num1 * num2;
        displayResult(num1, "*", num2, result);
    }
 
    // Divides num1 by num2 and displays the result
    // Checks for division by zero first and prints an error if the user tries it
    public static void division(double num1, double num2) {
        if (num2 == 0) {
            System.out.println();
            System.out.println("=============================================================================");
            System.out.println("                   [ERROR] Division by zero is undefined.                    ");
            System.out.println("            Even this calculator has limits. Try a different number.         ");
            System.out.println("=============================================================================");
            System.out.println();
        } else {
            double result = num1 / num2;
            displayResult(num1, "/", num2, result);
        }
    }
 
    // Calculates the average of all numbers in the array
    public static double avgVal(double[] arr) {
        double total = 0;
        for (double num : arr) {
            total += num;
        }
        return total / arr.length;
    }
 
    // Finds the largest number in the array
    public static double maxVal(double[] arr) {
        double max = arr[0];
        for (double num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }
 
    // Finds the smallest number in the array
    public static double minVal(double[] arr) {
        double min = arr[0];
        for (double num : arr) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }
 
    // Handles all result formatting for the entire program
    // Always displays in the format:  num1 operator num2 = result
    // Trims trailing zeros so 7.2500 shows as 7.25
    public static void displayResult(double num1, String operator, double num2, double result) {
 
        // Format the result to 4 decimal places and trim trailing zeros
        String formattedResult = df.format(result);
 
        // Format the input numbers as well so they look nice in the output
        String formattedNum1 = df.format(num1);
 
        // Format num2 as well so it looks nice in the output
        String formattedNum2 = df.format(num2);
 
        // Print the result in the format:  num1 operator num2 = result
        System.out.println();
        System.out.println(" " + formattedNum1 + " " + operator + " " + formattedNum2 + " = " + formattedResult);
        System.out.println();
    }
}