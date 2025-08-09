import java.util.Scanner;
public class StoreValues {
    public static void main(String[] args) {
        double[] value = new double[10];
        double total = 0.0;
        Scanner scanner = new Scanner(System.in);
        int i = 0;

        while(true) {
            System.out.println("Enter the " + (i+1) + " number: ");
            double input  = scanner.nextDouble();

            if(input <= 0) {
                System.out.println("Either the number is negative or zero.");
                break;
            }
            if(i < value.length) {
                value[i] = input;
                i++;
            } else {
                System.out.println("Limit  has reached.");
                break;
            }
        }
                for (int j = 0; j < i; j++) {
                    total += value[j];
                }
        
                System.out.println("The numbers entered are:");
                for (int j = 0; j < i; j++) {
                    System.out.println(value[j]);
                }
        
                System.out.println("The total value is " + total);
        
                scanner.close();
    }
}
