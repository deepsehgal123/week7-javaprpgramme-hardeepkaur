package week7program;

public class DiamondPattern {

    // Method to print a centered diamond
    public static void printDiamond() {
        int rows = 7; // number of rows in the top half
        int i = 1;

        // Top half of the diamond
        while (i <= rows) {
            int spaces = rows - i;
            int j = 1;

            // Print leading spaces
            while (spaces > 0) {
                System.out.print(" ");
                spaces--;
            }

            // Print stars
            int stars = 2 * i - 1;
            while (stars > 0) {
                System.out.print("*");
                stars--;
            }

            System.out.println();
            i++;
        }

        // Bottom half of the diamond
        i = rows - 1;
        while (i >= 1) {
            int spaces = rows - i;
            int j = 1;

            // Print leading spaces
            while (spaces > 0) {
                System.out.print(" ");
                spaces--;
            }

            // Print stars
            int stars = 2 * i - 1;
            while (stars > 0) {
                System.out.print("*");
                stars--;
            }

            System.out.println();
            i--;
        }
    }

    // Main method
    public static void main(String[] args) {
        printDiamond();
    }
}