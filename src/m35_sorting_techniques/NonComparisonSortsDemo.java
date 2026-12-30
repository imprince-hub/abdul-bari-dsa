package m35_sorting_techniques;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;

// Lectures 5 to 7.
public class NonComparisonSortsDemo {
    public static void main(String[] args) {
        demoCountSort();
        demoBins();
        demoBinSort();
        demoRadixSort();
        demoRadixBigKeys();
    }

    // Lecture 5.
    // Expected: "count sort", the lines of showSamples, then
    //   [5, 1000001]: IllegalArgumentException: key too large: 1000001
    //   [5, 2147483647]: IllegalArgumentException: key too large: 2147483647
    //   random check: 2000 arrays, failures = 0
    //   1000000 keys sorted = true
    // then an empty line
    private static void demoCountSort() {
        System.out.println("count sort");
        showSamples(NonComparisonSorts::countSort);
        showSort(NonComparisonSorts::countSort, 5, 1_000_001);
        showSort(NonComparisonSorts::countSort, 5, Integer.MAX_VALUE);
        showRandomCheck(NonComparisonSorts::countSort, 100);
        showLarge(NonComparisonSorts::countSort);
        System.out.println();
    }

    // Lecture 6. Three bins, keys 12 and 22 go into bin 2, key 30 into bin 0.
    // Expected:
    //   isEmpty(2) = false, isEmpty(1) = true
    //   delete(2) = 12
    //   delete(2) = 22
    //   isEmpty(2) = true
    //   delete(2): NoSuchElementException: bin is empty: 2
    //   collect: [30, 42, 52]
    //   isEmpty(0) = true, isEmpty(2) = true
    //   count 0: IllegalArgumentException: count must be positive: 0
    // then an empty line
    // 42 and 52 go into bin 2 after it was emptied. If they get lost, delete left an old node in last[2].
    private static void demoBins() {
        Bins bins = new Bins(3);
        bins.insert(2, 12);
        bins.insert(2, 22);
        bins.insert(0, 30);
        System.out.println("isEmpty(2) = " + bins.isEmpty(2) + ", isEmpty(1) = " + bins.isEmpty(1));
        System.out.println("delete(2) = " + bins.delete(2));
        System.out.println("delete(2) = " + bins.delete(2));
        System.out.println("isEmpty(2) = " + bins.isEmpty(2));
        printError("delete(2)", () -> bins.delete(2));
        bins.insert(2, 42);
        bins.insert(2, 52);
        int[] keys = new int[3];
        bins.collect(keys);
        System.out.println("collect: " + Arrays.toString(keys));
        System.out.println("isEmpty(0) = " + bins.isEmpty(0) + ", isEmpty(2) = " + bins.isEmpty(2));
        printError("count 0", () -> new Bins(0));
        System.out.println();
    }

    // Lecture 6.
    // Expected: "bin sort", then the same lines as in demoCountSort
    private static void demoBinSort() {
        System.out.println("bin sort");
        showSamples(NonComparisonSorts::binSort);
        showSort(NonComparisonSorts::binSort, 5, 1_000_001);
        showSort(NonComparisonSorts::binSort, 5, Integer.MAX_VALUE);
        showRandomCheck(NonComparisonSorts::binSort, 100);
        showLarge(NonComparisonSorts::binSort);
        System.out.println();
    }

    // Lecture 7.
    // Expected: "radix sort", the lines of showSamples, then
    //   [237, 146, 259, 348, 152, 163, 235, 48, 36, 62] -> [36, 48, 62, 146, 152, 163, 235, 237, 259, 348]
    //   random check: 2000 arrays, failures = 0
    //   1000000 keys sorted = true
    // then an empty line
    private static void demoRadixSort() {
        System.out.println("radix sort");
        showSamples(NonComparisonSorts::radixSort);
        showSort(NonComparisonSorts::radixSort, 237, 146, 259, 348, 152, 163, 235, 48, 36, 62);
        showRandomCheck(NonComparisonSorts::radixSort, 5000);
        showLarge(NonComparisonSorts::radixSort);
        System.out.println();
    }

    // Lecture 7. Keys that countSort and binSort refuse: radix sort still needs only 10 bins.
    // Expected:
    //   [5, 1000001] -> [5, 1000001]
    //   [2147483647, 5, 1999999999, 1000000000] -> [5, 1000000000, 1999999999, 2147483647]
    //   random check: 2000 arrays, failures = 0
    // then an empty line
    // An ArrayIndexOutOfBoundsException here: place is an int, went past the int range and became negative.
    private static void demoRadixBigKeys() {
        showSort(NonComparisonSorts::radixSort, 5, 1_000_001);
        showSort(NonComparisonSorts::radixSort, Integer.MAX_VALUE, 5, 1_999_999_999, 1_000_000_000);
        showRandomCheck(NonComparisonSorts::radixSort, Integer.MAX_VALUE);
        System.out.println();
    }

    // Expected, the same for all three sorts:
    //   [] -> []
    //   [7] -> [7]
    //   [0, 0] -> [0, 0]
    //   [6, 3, 9, 10, 15, 6, 8, 12, 3, 6] -> [3, 3, 6, 6, 6, 8, 9, 10, 12, 15]
    //   [5, 4, 3, 2, 1, 0] -> [0, 1, 2, 3, 4, 5]
    //   [4, 2, -1, 3]: IllegalArgumentException: key must not be negative: -1
    private static void showSamples(Consumer<int[]> sort) {
        showSort(sort);
        showSort(sort, 7);
        showSort(sort, 0, 0);
        showSort(sort, 6, 3, 9, 10, 15, 6, 8, 12, 3, 6);
        showSort(sort, 5, 4, 3, 2, 1, 0);
        showSort(sort, 4, 2, -1, 3);
    }

    // One line: the keys before and after, or the exception. A sort that throws must leave the keys unchanged.
    private static void showSort(Consumer<int[]> sort, int... keys) {
        int[] before = keys.clone();
        try {
            sort.accept(keys);
            System.out.println(Arrays.toString(before) + " -> " + Arrays.toString(keys));
        } catch (IllegalArgumentException e) {
            String changed = Arrays.equals(keys, before) ? "" : " (but the keys were changed)";
            System.out.println(Arrays.toString(before) + ": IllegalArgumentException: " + e.getMessage() + changed);
        }
    }

    // 2000 random arrays with 0 to 50 keys from 0 to bound - 1, checked against Arrays.sort.
    private static void showRandomCheck(Consumer<int[]> sort, int bound) {
        Random random = new Random(42);
        int failures = 0;
        for (int round = 0; round < 2000; round++) {
            int[] keys = random.ints(random.nextInt(51), 0, bound).toArray();
            if (!sortsLikeJava(sort, keys)) {
                failures++;
            }
        }
        System.out.println("random check: 2000 arrays, failures = " + failures);
    }

    // 1000000 random keys from 0 to 1000000, the biggest key that countSort and binSort allow.
    private static void showLarge(Consumer<int[]> sort) {
        int[] keys = new Random(43).ints(1_000_000, 0, NonComparisonSorts.MAX_KEY + 1).toArray();
        keys[0] = NonComparisonSorts.MAX_KEY;
        System.out.println("1000000 keys sorted = " + sortsLikeJava(sort, keys));
    }

    private static boolean sortsLikeJava(Consumer<int[]> sort, int[] keys) {
        int[] expected = keys.clone();
        Arrays.sort(expected);
        sort.accept(keys);
        return Arrays.equals(keys, expected);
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
