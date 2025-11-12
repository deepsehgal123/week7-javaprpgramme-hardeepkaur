package methodoverriding24;

// Step 5: Test class to call methods
public class Test2 {
    public static void main(String[] args) {

        // Step 5a: Create objects of child classes
        SBI s = new SBI();
        ICICI i = new ICICI();
        AXIS a = new AXIS();

        // Step 5b: Call the overridden methods
        System.out.println("SBI Rate of Interest: " + s.getRateOfInterest());
        System.out.println("ICICI Rate of Interest: " + i.getRateOfInterest());
        System.out.println("AXIS Rate of Interest: " + a.getRateOfInterest());
    }
}

