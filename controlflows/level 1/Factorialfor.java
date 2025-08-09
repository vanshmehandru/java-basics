import java.util.Scanner; 
public class Factorialfor { 
public static void main(String[] args) { 
Scanner scanner = new Scanner(System.in); 
System.out.print("Enter a positive integer: "); 
int number = scanner.nextInt();
if (number < 0) { 
System.out.println("Please enter a positive integer."); 
} 
int factorial = 1; 
for (int i = number; i > 0; i--) { 
factorial *= i; 
} 
System.out.println("Factorial is: 11" + factorial);
scanner.close(); 
} 
}