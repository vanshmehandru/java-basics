import java.util.Scanner; 

public class SumOfNum { 
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
        int total = 0; 
        int number; 
        System.out.println("Enter a number (0 to stop): "); 
        number = scanner.nextInt(); 
        while (number != 0) { 
            total += number; 
            System.out.println("Enter a number (0 to stop): "); 
            number = scanner.nextInt(); 
        } 
        System.out.println("The total sum is: "+ total); 
        scanner.close(); 
    } 
}