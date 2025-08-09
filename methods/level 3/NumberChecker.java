import java.util.Arrays;

public class NumberChecker {
    public static void main(String[] args) {
        int number = 153; // You can change this number to test with different inputs
        System.out.println("Number: " + number);

        int count = countDigits(number);
        System.out.println("Count of digits: " + count);

        int[] digits = getDigits(number);
        System.out.println("Digits: " + Arrays.toString(digits));

        boolean isDuck = isDuckNumber(digits);
        System.out.println("Is Duck Number? " + isDuck);

        boolean isArmstrong = isArmstrongNumber(number, digits);
        System.out.println("Is Armstrong Number? " + isArmstrong);

        findLargestAndSecondLargest(digits);
        findSmallestAndSecondSmallest(digits);
    }

    // Count the number of digits in the number
    public static int countDigits(int number) {
        return String.valueOf(Math.abs(number)).length();
    }

    // Store digits of the number in an array
    public static int[] getDigits(int number) {
        String numStr = String.valueOf(Math.abs(number));
        int[] digits = new int[numStr.length()];
        for (int i = 0; i < numStr.length(); i++) {
            digits[i] = numStr.charAt(i) - '0';
        }
        return digits;
    }

    // Check if a number is a Duck number (has at least one zero but doesn't start with zero)
    public static boolean isDuckNumber(int[] digits) {
        for (int i = 1; i < digits.length; i++) {
            if (digits[i] == 0) {
                return true;
            }
        }
        return false;
    }

    // Check if a number is an Armstrong number
    public static boolean isArmstrongNumber(int number, int[] digits) {
        int sum = 0;
        int power = digits.length;
        for (int digit : digits) {
            sum += Math.pow(digit, power);
        }
        return sum == number;
    }

    // Find the largest and second largest digits
    public static void findLargestAndSecondLargest(int[] digits) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int digit : digits) {
            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit > secondLargest && digit != largest) {
                secondLargest = digit;
            }
        }
        System.out.println("Largest digit: " + largest);
        System.out.println("Second Largest digit: " + (secondLargest != Integer.MIN_VALUE ? secondLargest : "Not available"));
    }

    // Find the smallest and second smallest digits
    public static void findSmallestAndSecondSmallest(int[] digits) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for (int digit : digits) {
            if (digit < smallest) {
                secondSmallest = smallest;
                smallest = digit;
            } else if (digit < secondSmallest && digit != smallest) {
                secondSmallest = digit;
            }
        }
        System.out.println("Smallest digit: " + smallest);
        System.out.println("Second Smallest digit: " + (secondSmallest != Integer.MAX_VALUE ? secondSmallest : "Not available"));
    }
}