import java.util.Scanner;
public class SpringSeason {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the date (1-31):");
        int date = input.nextInt();
        System.out.println("Enter the month (1-12):");
        int month = input.nextInt();
        if ((month == 3 && date >= 20) || (month > 3 && month < 6) || (month == 6 && date <= 20)) { 
            System.out.println("Its spring season");
    } else {
        System.out.println("Its not spring season");
    }
    input.close();
}
}