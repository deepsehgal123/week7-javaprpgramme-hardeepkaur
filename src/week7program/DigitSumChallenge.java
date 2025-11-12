package week7program;

public class DigitSumChallenge {
    // static method to calculate sum of digits
    public static int sumDigits(int number){
        // check invalid numbers(single-digit or negative)
        if (number < 10){
            return - 1;
        }

        int sum = 0;

        // Loop to process each digit
        while (number > 0) {
            int lastDigital = number % 10; // get Least-significant digit
            sum += lastDigital;            // add it to sum
            number = number / 10;          // remove Least-significant digit

        }

        return  sum;

    }

      // main method to test sumDigits
    public static void main(String[] args) {
        // testing valid numbers
        System.out.println(sumDigits(125)); // 1+2+5 = 8
        System.out.println(sumDigits(10));  //1+0 = 1
        System.out.println(sumDigits(99)); // 9+9 = 18

        // testing invalid numbers
        System.out.println(sumDigits(1)); // -1
        System.out.println(sumDigits(0)); // -1
        System.out.println(sumDigits(-5)); //-1
    }

}
