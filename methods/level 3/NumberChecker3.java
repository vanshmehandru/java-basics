import java.util.Arrays;

public class NumberChecker3 {

    public static void main(String[] args) {
        int number = 1221; // Try other values too (e.g., 1230, 101, 100)
        System.out.println("Number: " + number);

        int digitCount = countDigits(number);
        System.out.println("Count of digits: " + digitCount);

        int[] digits = getDigits(number);
        System.out.println("Original Digits: " + Arrays.toString(digits));

        int[] reversedDigits = reverseArray(digits);
        System.out.println("Reversed Digits: " + Arrays.toString(reversedDigits));

        boolean isSame = areArraysEqual(digits, reversedDigits);
        System.out.println("Are Original and Reversed Arrays Equal? " + isSame);

        boolean isPalindrome = isPalindromeNumber(digits);
        System.out.println("Is Palindrome Number? " + isPalindrome);

        boolean isDuck = isDuckNumber(digits);
        System.out.println("Is Duck Number? " + isDuck);
    }

    // Method to count digits
    public static int countDigits(int number) {
        return String.valueOf(Math.abs(number)).length();
    }

    // Method to store digits in an array
    public static int[] getDigits(int number) {
        String numStr = String.valueOf(Math.abs(number));
        int[] digits = new int[numStr.length()];
        for (int i = 0; i < numStr.length(); i++) {
            digits[i] = numStr.charAt(i) - '0';
        }
        return digits;
    }

    // Method to reverse the digits array
    public static int[] reverseArray(int[] arr) {
        int[] reversed = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            reversed[i] = arr[arr.length - 1 - i];
        }
        return reversed;
    }

    // Method to compare two arrays
    public static boolean areArraysEqual(int[] arr1, int[] arr2) {
        return Arrays.equals(arr1, arr2);
    }

    // Method to check if number is palindrome using digits
    public static boolean isPalindromeNumber(int[] digits) {
        int[] reversed = reverseArray(digits);
        return areArraysEqual(digits, reversed);
    }

    // Method to check if number is a Duck Number (has zero but doesn't start with zero)
    public static boolean isDuckNumber(int[] digits) {
        for (int i = 1; i < digits.length; i++) {
            if (digits[i] == 0) {
                return true;
            }
        }
        return false;
    }
}