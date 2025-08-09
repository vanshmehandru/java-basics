import java.util.Scanner;
public class MultiplicationResult {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number (6-9): ");
        int number = scanner.nextInt();

        if (number < 6 || number > 9) {
            System.out.println("Please enter a number between 6 and 9.");
        } else {
            int[] multiplicationResult = new int[10];
            for (int i = 0; i < multiplicationResult.length; i++) {
                multiplicationResult[i] = number * (i + 1);
            }

            System.out.println("Multiplication table for " + number + ":");
            for (int i = 0; i < multiplicationResult.length; i++) {
                System.out.println(number + " * " + (i + 1) + " = " + multiplicationResult[i]);
            }
        }

        scanner.close();
    }
}