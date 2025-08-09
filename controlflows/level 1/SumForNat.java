import java.util.Scanner; 
public class SumForNat { 
public static void main(String[] args) { 
Scanner scanner = new Scanner(System.in); 
System.out.println("Enter a natural number:"); 
int n = scanner.nextInt(); 
if (n <= 0) { 
System.out.println("Please enter a natural number greater than 0."); 
} 
int sumFormula = n*(n + 1) / 2; 
int sumForLoop = 0; 
for (int i=1; i<=n; i++) { 
sumForLoop += 1; 
} 
System.out.println("Sum using formula: " + sumFormula); 
System.out.println("Sum using for loop: "+ sumForLoop); 
System.out.println(sumFormula == sumForLoop? "Both results are correct!": "There is an error in the results."); 
scanner.close();
}
}