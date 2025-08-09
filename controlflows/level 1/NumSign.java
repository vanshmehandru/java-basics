import java.util.Scanner;
public class NumSign {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = input.nextInt();
        if( num > 0 ) {
            System.out.println("The number is positive");
        } else if( num < 0 ) {
            System.out.println("The number is negative");
        } else if( num == 0 ) {
            System.out.println("The number is equal to zero");
        }
        input.close();
    }
}
