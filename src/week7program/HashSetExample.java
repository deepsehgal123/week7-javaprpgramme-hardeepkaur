package week7program;

import java.util.HashSet;
import java.util.Set;

public class HashSetExample {
    public static void main(String[] args) {
        // 1) Create a HashSet that stores Integer objects
        Set<Integer> numbers = new HashSet<>();

        // 2) Add the numbers 4, 7 and 8 to the set
        numbers.add(4);
        numbers.add(7);
        numbers.add(8);

        // 3) Check which numbers from 1 to 10 are in the set
        for (int i = 1; i <= 10; i++) {
            if (numbers.contains(i)) {
                System.out.println(i + " is in the set.");
            } else {
                System.out.println(i + " is NOT in the set.");
            }
        }
    }
}

