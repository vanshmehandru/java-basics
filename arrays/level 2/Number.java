import java.util.Scanner;
public class Number {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
System.out.print(&quot;Enter a number: &quot;);
int number = scanner.nextInt();
int[] digits = new int[10];
int index = 0;
int maxDigit = 10;
while (number != 0) {
digits[index] = number % 10;
number = number / 10;
index++;
if (index == maxDigit) {
maxDigit += 10;
int[] temp = new int[maxDigit];
System.arraycopy(digits, 0, temp, 0, digits.length);
digits = temp;

}
}
int largest = Integer.MIN_VALUE;
int secondLargest = Integer.MIN_VALUE;
for (int i = 0; i &lt; index; i++) {
if (digits[i] &gt; largest) {
secondLargest = largest;
largest = digits[i];
} else if (digits[i] &gt; secondLargest &amp;&amp; digits[i] &lt; largest) {
secondLargest = digits[i];
}
}
System.out.println(&quot;Largest digit: &quot; + largest);
System.out.println(&quot;Second largest digit: &quot; + secondLargest);
}
}