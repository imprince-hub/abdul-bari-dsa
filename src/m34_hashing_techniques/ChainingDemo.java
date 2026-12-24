package m34_hashing_techniques;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

// Lecture 4.
public class ChainingDemo {
    public static void main(String[] args) {
        demoInsert();
        demoContains();
        demoDelete();
        demoNegativeKeys();
        demoOneSlot();
        demoRandomCheck();
    }

    // Capacity 10, keys inserted in this order: 16, 12, 25, 39, 6, 122, 5, 68, 75.
    // Expected:
    //   0: -
    //   1: -
    //   2: 12 -> 122
    //   3: -
    //   4: -
    //   5: 5 -> 25 -> 75
    //   6: 6 -> 16
    //   7: -
    //   8: 68
    //   9: 39
    //   size = 9, loadFactor = 0.9
    //   insert(25) again = false, size = 9
    // then an empty line
    // Each chain is sorted, whatever the insert order was.
    private static void demoInsert() {
        HashTable table = sampleTable();
        table.display();
        System.out.println("size = " + table.size() + ", loadFactor = " + table.loadFactor());
        System.out.println("insert(25) again = " + table.insert(25) + ", size = " + table.size());
        System.out.println();
    }

    // Same table.
    // Expected:
    //   contains(5) = true
    //   contains(25) = true
    //   contains(75) = true
    //   contains(15) = false
    //   contains(85) = false
    //   contains(40) = false
    // then an empty line
    // 15 is between 5 and 25 in chain 5, 85 is after the last key of chain 5, 40 has an empty chain.
    private static void demoContains() {
        HashTable table = sampleTable();
        int[] keys = {5, 25, 75, 15, 85, 40};
        for (int key : keys) {
            System.out.println("contains(" + key + ") = " + table.contains(key));
        }
        System.out.println();
    }

    // Same table: delete a middle key, a head, a last key, a missing key and the only key of a chain.
    // Expected:
    //   delete(25) = true
    //   delete(6) = true
    //   delete(122) = true
    //   delete(99) = false
    //   delete(68) = true
    //   0: -
    //   1: -
    //   2: 12
    //   3: -
    //   4: -
    //   5: 5 -> 75
    //   6: 16
    //   7: -
    //   8: -
    //   9: 39
    //   size = 5
    // then an empty line
    private static void demoDelete() {
        HashTable table = sampleTable();
        int[] keys = {25, 6, 122, 99, 68};
        for (int key : keys) {
            System.out.println("delete(" + key + ") = " + table.delete(key));
        }
        table.display();
        System.out.println("size = " + table.size());
        System.out.println();
    }

    // Capacity 5, keys -3, 2, -8, 0, Integer.MIN_VALUE, Integer.MAX_VALUE.
    // Expected:
    //   0: 0
    //   1: -
    //   2: -2147483648 -> -8 -> -3 -> 2 -> 2147483647
    //   3: -
    //   4: -
    // then an empty line
    // The chains are sorted by the key itself: compare with < and ==, do not subtract (that can overflow).
    private static void demoNegativeKeys() {
        HashTable table = new ChainingHashTable(5);
        int[] keys = {-3, 2, -8, 0, Integer.MIN_VALUE, Integer.MAX_VALUE};
        for (int key : keys) {
            table.insert(key);
        }
        table.display();
        System.out.println();
    }

    // Capacity 1: every key collides and the table is just one sorted linked list. Then an empty table and a
    // bad capacity.
    // Expected:
    //   0: 1 -> 2 -> 3
    //   loadFactor = 3.0
    //   empty: contains(1) = false, delete(1) = false
    //   capacity 0: IllegalArgumentException: capacity must be positive: 0
    // then an empty line
    private static void demoOneSlot() {
        HashTable table = new ChainingHashTable(1);
        table.insert(3);
        table.insert(1);
        table.insert(2);
        table.display();
        System.out.println("loadFactor = " + table.loadFactor());
        HashTable empty = new ChainingHashTable(3);
        System.out.println("empty: contains(1) = " + empty.contains(1) + ", delete(1) = " + empty.delete(1));
        printError("capacity 0", () -> new ChainingHashTable(0));
        System.out.println();
    }

    // Expected:
    //   500 random rounds, failures = 0
    // then an empty line
    private static void demoRandomCheck() {
        Random random = new Random(42);
        int failures = 0;
        for (int round = 0; round < 500; round++) {
            if (roundFailed(new ChainingHashTable(1 + random.nextInt(20)), random, 121)) {
                failures++;
            }
        }
        System.out.println("500 random rounds, failures = " + failures);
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

    private static HashTable sampleTable() {
        HashTable table = new ChainingHashTable(10);
        int[] keys = {16, 12, 25, 39, 6, 122, 5, 68, 75};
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
