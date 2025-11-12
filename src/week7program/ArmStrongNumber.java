package week7program;

import java.util.Scanner;

public class ArmStrongNumber {

    // Method to check if a number is Armstrong
    public static boolean isArmstrong(int number) {
        int originalNumber = number;
        int sum = 0;

        while (number > 0) {
            int digit = number % 10;       // extract last digit
            sum += digit * digit * digit;  // cube the digit and add to sum
            number = number / 10;          // remove last digit
        }

        return sum == originalNumber; // true if sum equals original number
    }

    // Main method to call isArmstrong
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number to check if it is Armstrong: ");
        int num = scanner.nextInt();

        if (isArmstrong(num)) {
            System.out.println(num + " is an Armstrong number.");
        } else {
            System.out.println(num + " is not an Armstrong number.");
        }

        scanner.close();
    }
}

