package methodoverriding24;

// Step 3: Another child class ICICI extends Bank
public class ICICI extends Bank {
    @Override
    public int getRateOfInterest() {
        return 7;  // ICICI gives 7% interest
    }
}

