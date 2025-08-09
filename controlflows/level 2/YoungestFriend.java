import java.util.Scanner;

public class YoungestFriend {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Amar's age: ");
        int amarAge = scanner.nextInt();
        System.out.println("Enter Amar's height: ");
        int amarHeight = scanner.nextInt();
        System.out.println("Enter Akbar's age: ");
        int akbarAge = scanner.nextInt();
        System.out.println("Enter Akbar's height: ");
        int akbarHeight = scanner.nextInt();
        System.out.println("Enter Anthony's age: ");
        int anthonyAge = scanner.nextInt();
        System.out.println("Enter Anthony's height: ");
        int anthonyHeight = scanner.nextInt();
    

        if(amarAge < akbarAge && amarAge < anthonyAge) {
            System.out.println("Amar is the youngest.");
        } else if(akbarAge < amarAge && akbarAge < anthonyAge) {
            System.out.println("Akbar is the youngest.");
        } else if(anthonyAge < amarAge && anthonyAge < akbarAge) {
            System.out.println("Anthony is the youngest");
        } 
        if(amarHeight > akbarHeight && amarHeight > anthonyHeight) {
            System.out.println("Amar is the tallest.");
        } else if(akbarHeight > amarHeight && akbarHeight > anthonyHeight) {
            System.out.println("Akbar is the tallest.");
        } else if(anthonyHeight > amarHeight && anthonyHeight > akbarHeight) {
            System.out.println("Anthony is the tallest.");
        }
        scanner.close();
    }
}
