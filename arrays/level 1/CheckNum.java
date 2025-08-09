import  java.util.Scanner;
public class CheckNum {
    public static void main(String[] args) {
        int[] numbers = new  int[5];
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter the number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        for (int j = 0;j < numbers.length; j++) {
            if(numbers[j] > 0) {
                System.out.println("The number " + numbers[j] + " is positive.");
                if(numbers[j] % 2 == 0) {
                    System.out.println("The number " + numbers[j] + " is even.");
                } else {
                    System.out.println("The number " + numbers[j] + " is odd.");
                }
            } else if(numbers[j] == 0) {
                System.out.println("The number " + numbers[j] + " is zero.");
            } else {
                System.out.println("The number " + numbers[j] + " is negative.");
            }
        }
        if(numbers[0] == numbers[numbers.length-1]) {
            System.out.println("The first and last number are the same.");
        } else if(numbers[0] > numbers[numbers.length-1]) {
            System.out.println("The first number is greater than the last number.");
        } else {
            System.out.println("The first number is less than the last number.");
        }
        
        scanner.close();
    }
}
