package week7program;

public class LeftAngleTriangle {
    // Method to print left-angled triangle
    public static void printLeftAngleTriangle(int rows) {
        for (int i = 1; i <= rows; i++) {        // Outer loop for rows
            for (int j = 1; j <= i; j++) {       // Inner loop for stars
                System.out.print("* ");
            }
            System.out.println();                 // Move to next line after each row
        }
    }

    // Main method to call printLeftAngleTriangle
    public static void main(String[] args) {
        int numberOfRows = 5;  // You can change this for bigger triangle
        printLeftAngleTriangle(numberOfRows);
    }
}

