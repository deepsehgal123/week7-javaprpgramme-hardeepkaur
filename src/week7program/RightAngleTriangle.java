package week7program;

public class RightAngleTriangle {

    // Method to display right-angled triangle of @
    public static void printRightAngleTriangle(int rows) {
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("@");
            }
            System.out.println(); // Move to next line
        }
    }

    // Main method to call printRightAngleTriangle
    public static void main(String[] args) {
        int numberOfRows = 5; // You can change this to any number
        printRightAngleTriangle(numberOfRows);
    }
}



