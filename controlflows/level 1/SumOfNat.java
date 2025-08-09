import java.util.Scanner; 
public class SumOfNat { 
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
        System.out.println("Enter a natural number: "); 
        int n = scanner.nextInt(); 
        if (n <= 0) { 
            System.out.println("Please enter a natural number greater than 0."); 
        } 
        int sumFormula = n * (n+1)/2; 
        int sumWhileLoop = 0; 
        for (int i=1; i<= n; i++) { 
            sumWhileLoop += i; 
        } 
    System.out.println("Sum using formula:" + sumFormula); 
    System.out.println("Sum using while loop: " + sumWhileLoop); 
    System.out.println(sumFormula == sumWhileLoop? "Both results are correct!": "There is a error in the results."); 
    scanner.close();
    } 
}