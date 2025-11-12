package week7program;

import java.util.Scanner;

public class ReadingUserInputChallenge {

    //Method to read 10 numbers and return their sum
    public static int readTenNumbersAndSum() {
        Scanner scanner = new Scanner(System.in);
        int count = 1;
        int sum = 0;

        while (count <= 10) {
            System.out.println("Enter number #" + count + ":");

            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                sum += number;
                count++;
            } else {
                System.out.println("Invalid Number");
            }

            scanner.nextLine(); // Clear buffer
        }

        scanner.close(); // Close Scanner
        return sum;
    }

    // Main method
    public static void main(String[] args) {
        // Call the method and store result
        int totalSum = readTenNumbersAndSum();

        // Print the sum
        System.out.println("Sum of all 10 numbers = " + totalSum);
    }
}