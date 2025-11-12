package week7program;

import java.util.ArrayList;

public class CompareArrayList {
    public static void main(String[] args) {
        // create c1
        ArrayList<String> c1 = new ArrayList<String>();
        c1.add("Red");
        c1.add("Green");
        c1.add("Black");
        c1.add("White");
        c1.add("Pink");

        // create c2 (initial)
        ArrayList<String> c2 = new ArrayList<String>();
        c2.add("Red");
        c2.add("Green");
        c2.add("Black");
        // note: c2 does not have White or Pink yet

        System.out.println("=== BEFORE adding Pink to c2 ===");
        compareAndReport(c1, c2);

        // Step requested: add "Pink" to c2
        c2.add("Pink");
        System.out.println("\nPerformed: c2.add(\"Pink\");");

        System.out.println("\n=== AFTER adding Pink to c2 ===");
        compareAndReport(c1, c2);
    }

    // helper method to run comparisons and print human-readable results
    public static void compareAndReport(ArrayList<String> c1, ArrayList<String> c2) {
        System.out.println("c1: " + c1);
        System.out.println("c2: " + c2);

        // 1) exact equality (order and elements)
        if (c1.equals(c2)) {
            System.out.println("Result: c1 and c2 are exactly equal (same elements in same order).");
        } else {
            System.out.println("Result: c1 and c2 are NOT exactly equal.");
        }

        // 2) containsAll checks
        System.out.println("c1 containsAll(c2)? " + c1.containsAll(c2));
        System.out.println("c2 containsAll(c1)? " + c2.containsAll(c1));

        // 3) elements in c1 not in c2
        ArrayList<String> missingFromC2 = new ArrayList<String>();
        for (String s : c1) {
            if (!c2.contains(s)) {
                missingFromC2.add(s);
            }
        }
        System.out.println("Elements in c1 but NOT in c2: " + missingFromC2);

        // 4) elements in c2 not in c1
        ArrayList<String> extraInC2 = new ArrayList<String>();
        for (String s : c2) {
            if (!c1.contains(s)) {
                extraInC2.add(s);
            }
        }
        System.out.println("Elements in c2 but NOT in c1: " + extraInC2);
    }
}
