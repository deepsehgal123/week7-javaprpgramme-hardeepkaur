package multilevelinheritance22;

// Step 7: Create TestInheritance class with main method
public class TestInheritance {

    public static void main(String[] args) {

            // Step 8: Create object of BabyDog
            BabyDog d = new BabyDog();

            // Step 9: Call methods (from all three classes)
            d.weep();  // from BabyDog class
            d.bark();  // from Dog class
            d.eat();   // from Animal class
        }
    }


