package week7program;

public class FirstAndLastDigitSum {

    public static int sumFirstAndLastDigit(int number) {
        if (number < 0) {
            return -1; // negative number → invalid
        }

        int lastDigit = number % 10; // last digit
        int firstDigit = number;

        // loop to find first digit
        while (firstDigit >= 10) {
            firstDigit /= 10; // keep dividing by 10 until first digit is found
        }

        return firstDigit + lastDigit; // sum of first and last digit
    }

    public static void main(String[] args) {
        // Calling sumFirstAndLastDigit method with different examples
        System.out.println(sumFirstAndLastDigit(252));   // 4
        System.out.println(sumFirstAndLastDigit(257));   // 9
        System.out.println(sumFirstAndLastDigit(0));     // 0
        System.out.println(sumFirstAndLastDigit(5));     // 10
        System.out.println(sumFirstAndLastDigit(-10));   // -1
    }

    }












