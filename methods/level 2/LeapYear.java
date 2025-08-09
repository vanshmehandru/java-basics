import java.util.*;
public class LeapYear
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.print("Enter a year: ");
int year = sc.nextInt();
if (year < 1582)
{
System.out.println("Please enter a year >= 1582 (Gregorian calendar)");
System.exit(0);
}
if (isLeapYear(year))
{
System.out.println(year + " is a Leap Year");
}
else
{
System.out.println(year + " is not a Leap Year");
}
sc.close();
}
public static boolean isLeapYear(int year)
{
return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
}
}
