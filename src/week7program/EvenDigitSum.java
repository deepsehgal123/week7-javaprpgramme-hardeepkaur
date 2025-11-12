package week7program;

public class EvenDigitSum {
    // Method to calculate sum of even digits
    public static int getEvenDigitSum(int number) {
        if (number < 0) {
            return -1; // invalid input
        }

        int sum = 0;

        while (number > 0) {
            int digit = number % 10; // extract last digit
            if (digit % 2 == 0) {    // check if digit is even
                sum += digit;
            }
            number = number / 10;    // remove last digit
        }

        return sum;
    }

    // Main method to call getEvenDigitSum
    public static void main(String[] args) {
        // Test cases
        System.out.println("Even digit sum of 123456789 = " + getEvenDigitSum(123456789)); // 20
        System.out.println("Even digit sum of 252 = " + getEvenDigitSum(252));             // 4
        System.out.println("Even digit sum of -22 = " + getEvenDigitSum(-22));             // -1
    }
}

