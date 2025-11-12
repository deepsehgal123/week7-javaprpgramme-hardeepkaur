package week7program;

public class SharedDigit {

    // Method to check if two numbers have a shared digit
    public static boolean hasSharedDigit(int num1, int num2) {
        // Check if numbers are within range 10-99
        if (num1 < 10 || num1 > 99 || num2 < 10 || num2 > 99) {
            return false;
        }

        // Extract digits of num1
        int num1FirstDigit = num1 / 10;
        int num1SecondDigit = num1 % 10;

        // Extract digits of num2
        int num2FirstDigit = num2 / 10;
        int num2SecondDigit = num2 % 10;

        // Check for any shared digit
        if (num1FirstDigit == num2FirstDigit || num1FirstDigit == num2SecondDigit ||
                num1SecondDigit == num2FirstDigit || num1SecondDigit == num2SecondDigit) {
            return true;
        }

        return false;
    }

    // Main method to call hasSharedDigit
    public static void main(String[] args) {
        // Test cases
        System.out.println("12 and 23 have shared digit? " + hasSharedDigit(12, 23)); // true
        System.out.println("9 and 99 have shared digit? " + hasSharedDigit(9, 99));   // false
        System.out.println("15 and 55 have shared digit? " + hasSharedDigit(15, 55)); // true
        System.out.println("34 and 78 have shared digit? " + hasSharedDigit(34, 78)); // false
    }
}

