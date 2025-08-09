import java.util.Scanner;

public class FizzBuzzz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter a number: ");
        int num = scanner.nextInt();
        
        int a=0;
        if(num >= 0) {
            while(a<=num) {
                if(a % 3 == 0 && a % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if(a % 3 == 0) {
                    System.out.println("Fizz");
                } else if(a % 5 == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(a);
                }
                a++;
            }
        } else {
            System.out.println("Invalid Input");
        }
        scanner.close();
    }
}
