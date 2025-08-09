import java.util.*;
public class NumberAnalyzer
{
public static boolean isPositive(int num)
{
return num > 0;
}
public static boolean isEven(int num)
{
return num % 2 == 0;
}
public static int compare(int num1, int num2)
{
if (num1 > num2)
{
return 1;
}
else if (num1 == num2)
{
return 0;
}
else
{
return -1;
}
}
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
int[] numbers = new int[5];
// Get input for 5 numbers
for (int i = 0; i < numbers.length; i++)
{
System.out.print("Enter number " + (i+1) + ": ");
numbers[i] = sc.nextInt();
}
// Analyze each number
for (int i = 0; i < numbers.length; i++)
{
if (isPositive(numbers[i]))
{
System.out.print("Number " + numbers[i] + " is positive and ");
if (isEven(numbers[i]))
{
System.out.println("even");
}
else
{
System.out.println("odd");
}
}
else
{
System.out.println("Number " + numbers[i] + " is negative");
}
}
// Compare first and last elements
int comparison = compare(numbers[0], numbers[numbers.length-1]);
System.out.print("\nComparing first (" + numbers[0] + ") and last (" + numbers[numbers.length-1] + ") numbers: ");
if (comparison == 1)
{
System.out.println("First number is greater");
}
else if (comparison == 0)
{
System.out.println("Numbers are equal");
}
else
{
System.out.println("First number is less");
}
sc.close();
}
}

