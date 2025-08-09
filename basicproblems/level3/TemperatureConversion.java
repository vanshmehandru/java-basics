import java.util.Scanner;

public class TemperatureConversion {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt the user to enter the temperature in Celsius
        System.out.print("Enter the temperature in Celsius: ");
        double celsius = scanner.nextDouble();
        
        // Convert Celsius to Fahrenheit using the formula: (°C × 9/5) + 32 = °F
        double fahrenheit = (celsius * 9 / 5) + 32;
        
        // Print the result
        System.out.println("The " + celsius + " Celsius is " + fahrenheit + " Fahrenheit.");
        
        // Close the Scanner
        scanner.close();
    }
}
