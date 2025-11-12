package methodoverriding23;

public class Bike2 extends Vehicle {
    // Step 3a: Override the run() method
    @Override
    public void run() {
        System.out.println("Bike is running safely");
    }

    // Step 3b: Main method to call the method
    public static void main(String[] args) {
        // Step 3c: Create an object of Bike2
        Bike2 obj = new Bike2();

        // Step 3d: Call the run() method
        obj.run();  // This calls the overridden method in Bike2
    }
}




