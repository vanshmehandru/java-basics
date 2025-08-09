import java.util.Scanner;   
public class GradeCal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your marks for the following subjects: \n");

        System.out.print("Physics: ");
        int physics = scanner.nextInt();

        System.out.print("Chemistry: ");
        int chemistry = scanner.nextInt();

        System.out.print("Maths: "); 
        int maths = scanner.nextInt();

        int total = physics + chemistry + maths;
        double percentage = (total / 300.0) * 100;

        System.out.println("Average marks: " + total);

        if(percentage >= 80) {
            System.out.println("Grade: A");
            System.out.println("Level 4");
        } else if(percentage >= 70 && percentage <80) {
            System.out.println("Grade: B");
            System.out.println("Level 3");
        } else if(percentage >= 60 && percentage <70) {
            System.out.println("Grade: C");
            System.out.println("Level 2");
        } else if(percentage >= 50 && percentage <60) {
            System.out.println("Grade: D");
            System.out.println("Level 1");
        } else if(percentage >= 40 && percentage <50) {
            System.out.println("Grade: E");
            System.out.println("Level 1");
        } else if(percentage < 40) {
            System.out.println("Grade: R");
            System.out.println("Remidial Standard");
        }
        scanner.close();
    }
}
