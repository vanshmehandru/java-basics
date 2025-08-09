import java.util.Scanner;
public class SmallestNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int  number1 = input.nextInt();
        System.out.println("Enter the second number: ");
        int number2 = input.nextInt();
        System.out.println("Enter the third number: ");
        int number3 = input.nextInt();
        if ( number1 < number2 && number1 < number3) {
            System.out.println("Number 1 is the smallest");
        } else if ( number2 < number3 && number2 < number1) {
            System.out.println("Number 2 is the smallest");
        } else if ( number3 < number2 && number3 < number1) {
            System.out.println("Number 3 is the smallest");
        } else {
            System.out.println("Either the numbers are equal or Invalid Input");
        }
        input.close();
    }
    
}
