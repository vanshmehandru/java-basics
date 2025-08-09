import java.util.Arrays;
public class NumberChecker2 {
public static void main(String[] args) {
int number = 1729; // You can change this to test with different numbers
System.out.println(&quot;Number: &quot; + number);
int digitCount = countDigits(number);
System.out.println(&quot;Count of digits: &quot; + digitCount);
int[] digits = getDigits(number);
System.out.println(&quot;Digits: &quot; + Arrays.toString(digits));
int digitSum = sumOfDigits(digits);
System.out.println(&quot;Sum of digits: &quot; + digitSum);
int digitSquareSum = sumOfSquares(digits);
System.out.println(&quot;Sum of squares of digits: &quot; + digitSquareSum);
boolean isHarshad = isHarshadNumber(number, digitSum);
System.out.println(&quot;Is Harshad Number? &quot; + isHarshad);
int[][] frequency = digitFrequency(digits);
System.out.println(&quot;Digit Frequencies:&quot;);
for (int i = 0; i &lt; frequency.length; i++) {
if (frequency[i][1] &gt; 0) {
System.out.println(&quot;Digit &quot; + frequency[i][0] + &quot; -&gt; &quot; + frequency[i][1] + &quot; times&quot;);
}
}
}

// Method to count digits in a number
public static int countDigits(int number) {
return String.valueOf(Math.abs(number)).length();
}
// Method to store digits in an array
public static int[] getDigits(int number) {
String numStr = String.valueOf(Math.abs(number));
int[] digits = new int[numStr.length()];
for (int i = 0; i &lt; numStr.length(); i++) {
digits[i] = numStr.charAt(i) - &#39;0&#39;;
}
return digits;
}
// Method to find sum of digits public
static int sumOfDigits(int[] digits) {
int sum = 0; for
(int digit : digits) {
sum += digit;
}
return sum;
}
// Method to find sum of squares of digits
public static int sumOfSquares(int[] digits) {
int sum = 0; for
(int digit : digits) {
sum += Math.pow(digit, 2);
}
return sum;
}
// Method to check if number is Harshad number public static
boolean isHarshadNumber(int number, int digitSum) { return
number % digitSum == 0;
}
// Method to find frequency of each digit using a 2D array
public static int[][] digitFrequency(int[] digits) {
int[][] freq = new int[10][2]; // 0-9 digits
// Initialize digit values
for (int i = 0; i &lt; 10; i++) {

freq[i][0] = i;
freq[i][1] = 0;
}
// Count frequency
for (int digit : digits) {
freq[digit][1]++;
}
return freq;
}
}