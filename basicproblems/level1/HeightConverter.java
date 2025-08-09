import java.util.Scanner;
public class HeightConverter {
public static void main(String[] args) { Scanner input = new Scanner(System.in);

// Taking user input for height in cm 
System.out.print("Enter your height in cm: "); 
double heightCm = input.nextDouble();

// Conversion factors
double inches = heightCm / 2.54; int feet = (int) (inches / 12);
int remainingInches = (int) (inches % 12);


// Displaying results
System.out.println("Your height in cm is " + heightCm +
" while in feet is " + feet + " and inches is " + remainingInches);


input.close();
}
}
