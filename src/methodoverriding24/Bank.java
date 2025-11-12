package methodoverriding24;

// Step 1: Parent class
public class Bank {
    // Step 1a: Create a method that returns rate of interest
    public int getRateOfInterest() {
        return 0;  // Default value, since a generic bank has no specific interest rate
    }
}

