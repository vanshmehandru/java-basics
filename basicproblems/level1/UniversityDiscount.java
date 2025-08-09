import java.util.Scanner;


public class UniversityDiscount {
public static void main(String[] args) { Scanner input = new Scanner(System.in);

// Taking user input for fee and discount percentage 
System.out.print("Enter the student fee (INR): "); 
double fee = input.nextDouble();
 

System.out.print("Enter the discount percentage: "); double discountPercent = input.nextDouble();

// Calculating discount amount
double discountAmount = (fee * discountPercent) / 100; double finalFee = fee - discountAmount;

// Displaying results
System.out.println("The discount amount is INR " + discountAmount + " and final discounted fee is INR " + finalFee);


input.close();
}
}
