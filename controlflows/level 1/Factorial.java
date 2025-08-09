import java.util.Scanner; 
public class Factorial { 
public static void main(String[] args) { 
Scanner scanner = new Scanner(System.in); 
System.out.print("Enter a positive integer: "); 
int number = scanner.nextInt(); 
if (number < 0) { 
System.out.println("Please enter a positive integer."); 
} 
int factorial = 1; 
while (number > 0) { 
factorial *= number; 
number--; 
} 
System.out.println("Factorial is:" + factorial); 
scanner.close();
} 
}