import java.util.*;
public class Factors
{
public static int[] findFactors(int num)
{
int count = 0;
// First loop to count factors
for(int i = 1; i <= num; i++)
{
if(num % i == 0)
{
count++;
}
}
int[] factors = new int[count];
int index = 0;
// Second loop to store factors
for(int i = 1; i <= num; i++)
{
if(num % i == 0)
{
factors[index] = i;
index++;
}
}
return factors;
}
public static int findSum(int[] factors)
{
int sum = 0;
for(int factor : factors)
{
sum += factor;
}
return sum;
}
public static long findProduct(int[] factors)
{
long product = 1;
for(int factor : factors)
{
product *= factor;
}
return product;
}
public static double findSquareSum(int[] factors)
{
double squareSum = 0;
for(int factor : factors)
{
squareSum += Math.pow(factor, 2);
}
return squareSum;
}
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.print("Enter a number: ");
int number = sc.nextInt();
int[] factors = findFactors(number);
System.out.print("Factors are: ");
for(int factor : factors) {
System.out.print(factor + " ");
}
System.out.println();
System.out.println("Sum of factors: " + findSum(factors));
System.out.println("Product of factors: " + findProduct(factors));
System.out.println("Sum of squares of factors: " + findSquareSum(factors));
sc.close();
}
}
