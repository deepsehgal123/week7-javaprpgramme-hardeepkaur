package abstractexample21;

public class TestAbstraction {
    // Step 7: Create TestAbstraction class to test everything
    public static void main(String[] args) {

        // Step 8: Create Shape reference and assign Circle object
        Shape s1 = new Circle(); // object of Circle class
        // Step 9: Call draw() method (Circle version executes)
        s1.draw(); // Output: drawing circle

        // Step 10: Create another Shape reference for Rectangle
        Shape s2 = new Rectangle(); // object of Rectangle class
        // Step 11: Call draw() method (Rectangle version executes)
        s2.draw(); // Output: drawing rectangle

        // Step 12: Reuse s1 reference and assign new Rectangle object
        s1 = new Rectangle();
        // Step 13: Call draw() method again (now Rectangle’s version)
        s1.draw(); // Output: drawing rectangle
    }
}

