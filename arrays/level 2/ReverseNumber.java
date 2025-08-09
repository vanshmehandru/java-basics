import java.util.Scanner;
public class ReverseNumber {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
System.out.print(&quot;Enter a number: &quot;);
int number = scanner.nextInt();
int[] digits = new int[10];
int index = 0;
while (number != 0) {
digits[index] = number % 10;
number = number / 10;
index++;
}
System.out.println(&quot;Reversed number:&quot;);
for (int i = 0; i &lt; index; i++) {
System.out.print(digits[i]);
}
}
}