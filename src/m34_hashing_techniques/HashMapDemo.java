package m34_hashing_techniques;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

// Lecture 7.
public class HashMapDemo {
    public static void main(String[] args) {
        demoPutGet();
        demoRehash();
        demoRemove();
        demoWordCount();
        demoErrors();
        demoRandomCheck();
    }

    // Expected:
    //   put(Amit, 70) = true
    //   put(Neha, 85) = true
    //   put(Amit, 90) = false
    //   get(Amit) = 90, get(Neha) = 85
    //   containsKey(Ravi) = false, getOrDefault(Ravi, 0) = 0
    //   size = 2
    // then an empty line
    // The key is a new String object, so this works only if keys are compared with equals.
    private static void demoPutGet() {
        ChainedHashMap<String, Integer> marks = new ChainedHashMap<>();
        System.out.println("put(Amit, 70) = " + marks.put("Amit", 70));
        System.out.println("put(Neha, 85) = " + marks.put("Neha", 85));
        System.out.println("put(Amit, 90) = " + marks.put("Amit", 90));
        System.out.println("get(Amit) = " + marks.get(new String("Amit")) + ", get(Neha) = " + marks.get("Neha"));
        System.out.println("containsKey(Ravi) = " + marks.containsKey("Ravi")
                + ", getOrDefault(Ravi, 0) = " + marks.getOrDefault("Ravi", 0));
        System.out.println("size = " + marks.size());
        System.out.println();
    }

    // Keys 1, 5, 9, then 2. Starting capacity 4.
    // Expected:
    //   size = 3, capacity = 4
    //   0: -
    //   1: 9=nine -> 5=five -> 1=one
    //   2: -
    //   3: -
    //   size = 4, capacity = 8
    //   0: -
    //   1: 1=one -> 9=nine
    //   2: 2=two
    //   3: -
    //   4: -
    //   5: 5=five
    //   6: -
    //   7: -
    // then an empty line
    // 3 of 4 is exactly 0.75, no rehash yet. The 4th key makes it more, so capacity becomes 8,
    // and 5 moves to slot 5.
    private static void demoRehash() {
        ChainedHashMap<Integer, String> map = new ChainedHashMap<>();
        map.put(1, "one");
        map.put(5, "five");
        map.put(9, "nine");
        System.out.println("size = " + map.size() + ", capacity = " + map.capacity());
        map.display();
        map.put(2, "two");
        System.out.println("size = " + map.size() + ", capacity = " + map.capacity());
        map.display();
        System.out.println();
    }

    // Keys 1, 5, 9 share slot 1 (chain 9 -> 5 -> 1): remove the middle, then the last, then the head.
    // Expected:
    //   remove(5) = five
    //   remove(1) = one
    //   0: -
    //   1: 9=nine
    //   2: -
    //   3: -
    //   remove(9) = nine, size = 0
    // then an empty line
    private static void demoRemove() {
        ChainedHashMap<Integer, String> map = new ChainedHashMap<>();
        map.put(1, "one");
        map.put(5, "five");
        map.put(9, "nine");
        System.out.println("remove(5) = " + map.remove(5));
        System.out.println("remove(1) = " + map.remove(1));
        map.display();
        System.out.println("remove(9) = " + map.remove(9) + ", size = " + map.size());
        System.out.println();
    }

    // The usual use of a map: counting.
    // Expected:
    //   to = 2, be = 2, or = 1, not = 1, size = 4
    // then an empty line
    private static void demoWordCount() {
        ChainedHashMap<String, Integer> counts = new ChainedHashMap<>();
        String[] words = {"to", "be", "or", "not", "to", "be"};
        for (String word : words) {
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        }
        System.out.println("to = " + counts.get("to") + ", be = " + counts.get("be") + ", or = " + counts.get("or")
                + ", not = " + counts.get("not") + ", size = " + counts.size());
        System.out.println();
    }

    // Expected:
    //   get on empty map: NoSuchElementException: key not found: Amit
    //   remove on empty map: NoSuchElementException: key not found: Amit
    //   put(null, 1): NullPointerException: key must not be null
    //   put(Amit, null): NullPointerException: value must not be null
    //   get(null): NullPointerException: key must not be null
    //   remove(null): NullPointerException: key must not be null
    //   size = 0
    // then an empty line
    private static void demoErrors() {
        ChainedHashMap<String, Integer> map = new ChainedHashMap<>();
        printError("get on empty map", () -> map.get("Amit"));
        printError("remove on empty map", () -> map.remove("Amit"));
        printError("put(null, 1)", () -> map.put(null, 1));
        printError("put(Amit, null)", () -> map.put("Amit", null));
        printError("get(null)", () -> map.get(null));
        printError("remove(null)", () -> map.remove(null));
        System.out.println("size = " + map.size());
        System.out.println();
    }

    // 500 rounds of 500 random puts, removes and gets, checked against java.util.HashMap. Keys -60..60.
    // Expected:
    //   500 random rounds, failures = 0
    // then an empty line
    private static void demoRandomCheck() {
        Random random = new Random(42);
        int failures = 0;
        for (int round = 0; round < 500; round++) {
            if (roundFailed(random)) {
                failures++;
            }
        }
        System.out.println("500 random rounds, failures = " + failures);
        System.out.println();
    }

    private static boolean roundFailed(Random random) {
        ChainedHashMap<Integer, Integer> map = new ChainedHashMap<>();
        Map<Integer, Integer> expected = new HashMap<>();
        for (int step = 0; step < 500; step++) {
            int key = random.nextInt(121) - 60;
            int action = random.nextInt(3);
            boolean same;
            if (action == 0) {
                boolean newKey = !expected.containsKey(key);
                expected.put(key, step);
                same = map.put(key, step) == newKey;
            } else if (action == 1 && expected.containsKey(key)) {
                same = map.remove(key).equals(expected.remove(key));
            } else {
                same = map.containsKey(key) == expected.containsKey(key)
                        && map.getOrDefault(key, -1).equals(expected.getOrDefault(key, -1));
            }
            if (!same || map.size() != expected.size() || map.size() > 0.75 * map.capacity()) {
                return true;
            }
        }
        return false;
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
