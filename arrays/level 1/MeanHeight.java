import java.util.Scanner;
public class MeanHeight {
    public static void main(String[] args) {
        double[] heights = new double[11];
        double sum = 0.0;
        double mean = 0.0;
        Scanner scanner = new Scanner(System.in);
        int i = 0;
        for (i = 0; i < heights.length; i++) {
            System.out.println("Enter the height of student " + (i+1) + ": ");
            double height = scanner.nextDouble();
            heights[i] = height;
            sum += heights[i];
        }
        mean = sum / i;
        System.out.println("The mean height of the students is " + mean);
        scanner.close();
    }
}
