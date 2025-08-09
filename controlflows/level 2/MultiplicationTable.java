import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number between (6-9): ");
        int number = scanner.nextInt();

        System.out.println("The table for " + number + "is as following" );

        for (int i = 1;i < 11;i++ ) {
            System.out.println(number + "*" + i + "=" + number*i);
        }
        scanner.close();
    }
}
