public class Encapsulate {
    // Step 1: Define class with private variables

    // Private variables — cannot be accessed directly outside this class
    private String name;
    private int rollNo;
    private int age;

    // Step 2: Setter method for name
    public void setName(String name) {
        this.name = name; // 'this' refers to current object's variable
    }

    // Step 3: Getter method for name
    public String getName() {
        return name;
    }

    // Step 4: Setter method for rollNo
    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    // Step 5: Getter method for rollNo
    public int getRollNo() {
        return rollNo;
    }

    // Step 6: Setter method for age
    public void setAge(int age) {
        this.age = age;
    }

    // Step 7: Getter method for age
    public int getAge() {
        return age;
    }
}

