import java.util.*;
public class FriendsComparison
{
public static String findYoungest(int[] ages, String[] names)
{
int minAge = ages[0];
String youngest = names[0];
for(int i = 1; i < ages.length; i++)
{
if(ages[i] < minAge)
{
minAge = ages[i];
youngest = names[i];
}
}
return youngest;
}
public static String findTallest(double[] heights, String[] names)
{
double maxHeight = heights[0];
String tallest = names[0];
for(int i = 1; i < heights.length; i++)
{
if(heights[i] > maxHeight)
{
maxHeight = heights[i];
tallest = names[i];
}
}
return tallest;
}
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
String[] names = {"Amar", "Akbar", "Anthony"};
int[] ages = new int[3];
double[] heights = new double[3];
// Get ages for all friends
for(int i = 0; i < 3; i++)
{
System.out.print("Enter age for " + names[i] + ": ");
ages[i] = sc.nextInt();
}
// Get heights for all friends
for(int i = 0; i < 3; i++)
{
System.out.print("Enter height (in cm) for " + names[i] + ": ");
heights[i] = sc.nextDouble();
}
// Find and display youngest friend
String youngest = findYoungest(ages, names);
System.out.println("\nYoungest friend is: " + youngest);
// Find and display tallest friend
String tallest = findTallest(heights, names);
System.out.println("Tallest friend is: " + tallest);
sc.close();
}
}
