import java.util.Scanner;
public class CanVote {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = input.nextInt();
        if ( age >= 18 ) {
            System.out.println("The person is eligible to vote!");
        } else {
            System.out.println("The person is not eligible to vote!");
        }
        input.close();
    }
}
