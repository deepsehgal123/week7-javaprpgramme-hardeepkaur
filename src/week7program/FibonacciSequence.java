package week7program;

public class FibonacciSequence {
    // Method to print first n Fibonacci numbers
    public static void printFibonacci(int n) {
        int first = 1;
        int second = 1;

        if (n >= 1) {
            System.out.print(first + " "); // print first number
        }
        if (n >= 2) {
            System.out.print(second + " "); // print second number
        }

        // Print remaining numbers
        for (int i = 3; i <= n; i++) {
            int next = first + second;
            System.out.print(next + " ");
            first = second;
            second = next;
        }

        System.out.println(); // Move to next line after sequence
    }

    // Main method to call printFibonacci
    public static void main(String[] args) {
        int numberOfTerms = 8; // Number of Fibonacci numbers to print
        printFibonacci(numberOfTerms);
    }
}


