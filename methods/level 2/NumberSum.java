import java.util.*;
public class NumberSum
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.print("Enter a natural number: ");
int n = sc.nextInt();
if (n <= 0)
{
System.out.println("Please enter a positive natural number");
System.exit(0);
}
long recursiveSum = findSumRecursive(n);
long formulaSum = findSumFormula(n);
System.out.println("\nSum using recursive method: " + recursiveSum);
System.out.println("Sum using formula n*(n+1)/2: " + formulaSum);
if (recursiveSum == formulaSum)
{
System.out.println("\nBoth methods give the same result!");
}
else
{
System.out.println("\nResults are different. There might be an error.");
}
sc.close();
}
public static long findSumRecursive(int n)
{
if (n == 1)
{
return 1;
}
return n + findSumRecursive(n - 1);
}
public static long findSumFormula(int n)
{
return (long) n * (n + 1) / 2;
}
}

