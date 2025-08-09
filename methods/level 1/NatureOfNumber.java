import java.util.Scanner;
public class NatureOfNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int result = checkNumberNature(number);
        
        if(result==0) {
            System.out.println("The number " + number + " is zero.");
        } else if (result==1)
         {
            System.out.println("The number " + number + " is positive.");
        } else if (result==-1)
         {
            System.out.println("The number " + number + " is negative.");
        }

        scanner.close();
    }

    public static int checkNumberNature(int number) {
        if (number > 0) {
            return 1; 
        } else if (number < 0) {
            return -1; 
        } else{
            return 0; 
        }
    }
    
}
