public class TestEncapsulation {

    // Step 8: Test class with main() method
    public static void main(String[] args) {

        // Step 9: Create object of Encapsulate class
        Encapsulate obj = new Encapsulate();

        // Step 10: Set values using setter methods
        obj.setName("Amit");
        obj.setAge(19);
        obj.setRollNo(51);

        // Step 11: Get values using getter methods
        System.out.println("Prime's name: " + obj.getName());
        System.out.println("Prime's age: " + obj.getAge());
        System.out.println("Prime's rollNo: " + obj.getRollNo());

        // Step 12: Try to access directly (not allowed)
        // System.out.println(obj.name); // ❌ Error: name has private access
    }
}

