package m34_hashing_techniques;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

// Lectures 5 and 6.
public class ProbingDemo {
    public static void main(String[] args) {
        demoLinearInsert();
        demoLinearDelete();
        demoLinearFull();
        demoLinearRandomCheck();
        demoClusters();
        demoQuadraticDelete();
        demoQuadraticNoFreeSlot();
        demoQuadraticRandomCheck();
    }

    // Lecture 5. Capacity 10, keys inserted in this order: 26, 30, 45, 23, 25, 43, 74, 19, 29.
    // Expected:
    //   [30, 29, _, 23, 43, 45, 26, 25, 74, 19]
    //   size = 9, loadFactor = 0.9
    //   insert(29) again = false
    //   contains(74) = true, contains(40) = false
    // then an empty line
    // 25 wants slot 5, finds 5 and 6 taken, lands in 7. 29 wants 9, goes around the end, lands in 1.
    private static void demoLinearInsert() {
        HashTable table = sampleLinear();
        table.display();
        System.out.println("size = " + table.size() + ", loadFactor = " + table.loadFactor());
        System.out.println("insert(29) again = " + table.insert(29));
        System.out.println("contains(74) = " + table.contains(74) + ", contains(40) = " + table.contains(40));
        System.out.println();
    }

    // Lecture 5. Same table.
    // Expected:
    //   delete(45) = true
    //   [30, 29, _, 23, 43, 25, 26, 74, _, 19]
    //   contains(25) = true, contains(74) = true
    //   delete(30) = true
    //   [29, _, _, 23, 43, 25, 26, 74, _, 19]
    //   delete(99) = false, size = 7
    // then an empty line
    // delete(45) leaves a hole in slot 5. Without rehashing, 25 (slot 7) and 74 (slot 8) could not be found.
    // delete(30): 29 moves from slot 1 back to slot 0.
    private static void demoLinearDelete() {
        HashTable table = sampleLinear();
        System.out.println("delete(45) = " + table.delete(45));
        table.display();
        System.out.println("contains(25) = " + table.contains(25) + ", contains(74) = " + table.contains(74));
        System.out.println("delete(30) = " + table.delete(30));
        table.display();
        System.out.println("delete(99) = " + table.delete(99) + ", size = " + table.size());
        System.out.println();
    }

    // Lecture 5. Capacity 3 with keys 0, 3, -1: full.
    // Expected:
    //   [0, 3, -1]
    //   contains(6) = false, insert(3) = false
    //   insert(6): IllegalStateException: table is full
    //   delete(0) = true, size = 2
    //   [3, _, -1]
    //   capacity 0: IllegalArgumentException: capacity must be positive: 0
    // then an empty line
    private static void demoLinearFull() {
        HashTable table = new LinearProbingHashTable(3);
        table.insert(0);
        table.insert(3);
        table.insert(-1);
        table.display();
        System.out.println("contains(6) = " + table.contains(6) + ", insert(3) = " + table.insert(3));
        printError("insert(6)", () -> table.insert(6));
        System.out.println("delete(0) = " + table.delete(0) + ", size = " + table.size());
        table.display();
        printError("capacity 0", () -> new LinearProbingHashTable(0));
        System.out.println();
    }

    // Lecture 5. Capacity 1 to 20, so the table is often completely full.
    // Expected:
    //   linear: 500 random rounds, failures = 0
    // then an empty line
    private static void demoLinearRandomCheck() {
        Random random = new Random(42);
        int failures = 0;
        for (int round = 0; round < 500; round++) {
            int capacity = 1 + random.nextInt(20);
            if (roundFailed(new LinearProbingHashTable(capacity), random, capacity)) {
                failures++;
            }
        }
        System.out.println("linear: 500 random rounds, failures = " + failures);
        System.out.println();
    }

    // Lectures 5 and 6. Keys 5, 16, 27, 38 in capacity 11: all have hash 5.
    // Expected:
    //   linear:    [_, _, _, _, _, 5, 16, 27, 38, _, _]
    //   quadratic: [_, _, _, 38, _, 5, 16, _, _, 27, _]
    // then an empty line
    // Linear: 5, 6, 7, 8, one cluster. Quadratic: 5, 5+1, 5+4, 5+9 = 14 mod 11 = 3, spread out.
    private static void demoClusters() {
        HashTable linear = new LinearProbingHashTable(11);
        HashTable quadratic = new QuadraticProbingHashTable(11);
        int[] keys = {5, 16, 27, 38};
        for (int key : keys) {
            linear.insert(key);
            quadratic.insert(key);
        }
        System.out.print("linear:    ");
        linear.display();
        System.out.print("quadratic: ");
        quadratic.display();
        System.out.println();
    }

    // Lecture 6. Capacity 7, keys 3, 10, 17: all have hash 3.
    // Expected:
    //   [17, _, _, 3, 10, _, _]
    //   delete(10) = true, delete(10) again = false
    //   [17, _, _, 3, x, _, _]
    //   contains(17) = true, insert(17) = false
    //   insert(24) = true, size = 3
    //   [17, _, _, 3, 24, _, _]
    // then an empty line
    // After delete(10), the search for 17 must go past the deleted slot 4. insert(17) must also see that 17 is
    // already in slot 0 and not put a second 17 in slot 4. 24 has hash 3 too and reuses slot 4.
    private static void demoQuadraticDelete() {
        HashTable table = new QuadraticProbingHashTable(7);
        table.insert(3);
        table.insert(10);
        table.insert(17);
        table.display();
        System.out.println("delete(10) = " + table.delete(10) + ", delete(10) again = " + table.delete(10));
        table.display();
        System.out.println("contains(17) = " + table.contains(17) + ", insert(17) = " + table.insert(17));
        System.out.println("insert(24) = " + table.insert(24) + ", size = " + table.size());
        table.display();
        System.out.println();
    }

    // Lecture 6. Capacity 7, keys 0, 7, 14, 21, 28: all have hash 0.
    // Expected:
    //   [0, 7, 21, _, 14, _, _]
    //   insert(28): IllegalStateException: no free slot for key: 28
    //   contains(28) = false, size = 4
    //   capacity -1: IllegalArgumentException: capacity must be positive: -1
    // then an empty line
    // i * i mod 7 is only ever 0, 1, 4 or 2, so 28 finds no slot although three are empty.
    // That is why the table should stay at most half full (here 3 keys).
    private static void demoQuadraticNoFreeSlot() {
        HashTable table = new QuadraticProbingHashTable(7);
        table.insert(0);
        table.insert(7);
        table.insert(14);
        table.insert(21);
        table.display();
        printError("insert(28)", () -> table.insert(28));
        System.out.println("contains(28) = " + table.contains(28) + ", size = " + table.size());
        printError("capacity -1", () -> new QuadraticProbingHashTable(-1));
        System.out.println();
    }

    // Lecture 6. Capacity 101 (prime), at most 50 keys, so an insert always finds a slot.
    // Expected:
    //   quadratic: 500 random rounds, failures = 0
    // then an empty line
    private static void demoQuadraticRandomCheck() {
        Random random = new Random(42);
        int failures = 0;
        for (int round = 0; round < 500; round++) {
            if (roundFailed(new QuadraticProbingHashTable(101), random, 50)) {
                failures++;
            }
        }
        System.out.println("quadratic: 500 random rounds, failures = " + failures);
        System.out.println();
    }

    // 500 random inserts, deletes and searches per round, checked against java.util.HashSet. Keys -60..60.
    // Returns true if the table ever gave a different answer or a different size.
    private static boolean roundFailed(HashTable table, Random random, int maxSize) {
        Set<Integer> expected = new HashSet<>();
        for (int step = 0; step < 500; step++) {
            int key = random.nextInt(121) - 60;
            int action = random.nextInt(3);
            boolean same;
            if (action == 0 && expected.size() < maxSize) {
                same = table.insert(key) == expected.add(key);
            } else if (action == 1) {
                same = table.delete(key) == expected.remove(key);
            } else {
                same = table.contains(key) == expected.contains(key);
            }
            if (!same || table.size() != expected.size()) {
                return true;
            }
        }
        for (int key = -60; key <= 60; key++) {
            if (table.contains(key) != expected.contains(key)) {
                return true;
            }
        }
        return false;
    }

    private static HashTable sampleLinear() {
        HashTable table = new LinearProbingHashTable(10);
        int[] keys = {26, 30, 45, 23, 25, 43, 74, 19, 29};
        for (int key : keys) {
            table.insert(key);
        }
        return table;
    }

    private static void printError(String label, Runnable action) {
        try {
            action.run();
            System.out.println(label + ": no exception");
        } catch (RuntimeException e) {
            System.out.println(label + ": " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
