package methodoverriding24;

// Step 2: Child class SBI extends Bank
public class SBI extends Bank{
    // Step 2a: Override the parent class method
    @Override
    public int getRateOfInterest() {
        return 8;  // SBI gives 8% interest
    }
}

