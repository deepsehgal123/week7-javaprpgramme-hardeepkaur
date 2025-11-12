package week7program;

public class Student5 {
    int id;
        String name;
        int age;

        // Constructor 1 (2 parameters)
        Student5(int i, String n) {
            id = i;
            name = n;
        }

        // Constructor 2 (3 parameters)
        Student5(int i, String n, int a) {
            id = i;
            name = n;
            age = a;
        }

        // Method to display info
        public void display() {
            System.out.println(id + " " + name + " " + age);
        }

        // Main method
        public static void main(String args[]) {
            Student5 s1 = new Student5(111, "Karan");      // calls 2-arg constructor
            Student5 s2 = new Student5(222, "Aryan", 25);  // calls 3-arg constructor

            s1.display();  // Output: 111 Karan 0
            s2.display();  // Output: 222 Aryan 25
        }
    }


