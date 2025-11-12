package week7program;

public class PalindromeNumber {

    // Method to check if a number is a palindrome
    public static boolean isPalindrome(int number) {
        int originalNumber = number; // store original number for comparison
        int reverse = 0;

        // Handle negative numbers correctly
        number = Math.abs(number);

        while (number > 0) {
            int lastDigit = number % 10;  // extract last digit
            reverse = reverse * 10 + lastDigit; // append last digit to reverse
            number = number / 10;         // remove last digit
        }

        // Check if original number and reverse are equal
        return Math.abs(originalNumber) == reverse;
    }

    // Main method to test isPalindrome
    public static void main(String[] args) {
        // Test cases
        System.out.println("-1221 is palindrome? " + isPalindrome(-1221)); // true
        System.out.println("707 is palindrome? " + isPalindrome(707));     // true
        System.out.println("11212 is palindrome? " + isPalindrome(11212)); // false
        System.out.println("12321 is palindrome? " + isPalindrome(12321)); // true
        System.out.println("-12321 is palindrome? " + isPalindrome(-12321)); // true
    }
}




