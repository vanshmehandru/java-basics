import java.util.Scanner;

public class TotalIncome {
    public static void main(String[] args) {
        //Create a scanner to get user input
        Scanner scanner = new Scanner(System.in);

        //Enter the salary
        System.out.print("Enter the Salary : ");
        double salary = scanner.nextDouble();

        //Enter the bonus
        System.out.print("Enter the Bonus : ");
        double bonus = scanner.nextDouble();

        //Calculate the sum
        double result = salary + bonus;

        //Print the output
        System.out.println("The salary is INR " + salary + "and bonus is INR " + bonus + "Hence Total Income is INR"+ result);

        //Close the scanner
        scanner.close();

    }
}
