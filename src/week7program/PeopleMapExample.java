package week7program;

import java.util.HashMap;
import java.util.Map;

public class PeopleMapExample {
    public static void main(String[] args) {
        // 1) Create a HashMap that maps names (String) to ages (Integer)
        Map<String, Integer> people = new HashMap<>();

        // 2) Put some key-value pairs into the map
        people.put("John", 25);
        people.put("Mary", 30);
        people.put("Steve", 35);
        people.put("Alice", 28);

        // 3) Use a for-each loop to iterate over the values in the map
        System.out.println("Ages in the map:");
        for (Integer age : people.values()) {
            System.out.println(age);
        }

        // (Optional) If you want to iterate keys or entries, here are examples:
        System.out.println("\nNames in the map:");
        for (String name : people.keySet()) {
            System.out.println(name);
        }

        System.out.println("\nEntries (name -> age):");
        for (Map.Entry<String, Integer> entry : people.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}


