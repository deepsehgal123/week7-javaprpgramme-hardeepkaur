package methodoverriding24;

// Step 4: Another child class AXIS extends Bank
public class AXIS extends Bank{
    @Override
    public int getRateOfInterest() {
        return 9;  // AXIS gives 9% interest
    }
}

