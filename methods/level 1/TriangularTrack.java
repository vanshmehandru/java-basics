import java.util.Scanner; 

public class TriangularTrack { 
    public static void main(String[] args) { 

        Scanner scanner = new Scanner(System.in); 

        System.out.print("Enter side 1 of the triangle (in meters): "); 

        double side1 = scanner.nextDouble(); 

        System.out.print("Enter side 2 of the triangle (in meters): "); 

        double side2 = scanner.nextDouble(); 

        System.out.print("Enter side 3 of the triangle (in meters): "); 

        double side3 = scanner.nextDouble(); 

 

        int rounds = calculateRounds(side1, side2, side3); 

        System.out.printf("You need to complete %d rounds to run 5 km.%n", rounds); 

    } 

 

    public static int calculateRounds(double side1, double side2, double side3) { 

        double perimeter = side1 + side2 + side3; 

        double distance = 5000; 

        return (int) Math.ceil(distance / perimeter); 

    } 

} 