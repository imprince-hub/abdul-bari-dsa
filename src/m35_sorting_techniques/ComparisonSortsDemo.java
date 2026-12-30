package m35_sorting_techniques;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;

// Lectures 1 to 4.
public class ComparisonSortsDemo {
    public static void main(String[] args) {
        demoIsSorted();
        demoSwap();
        demoBubbleSort();
        demoSelectionSort();
        demoInsertionSort();
    }

    // Lecture 1.
    // Expected:
    //   isSorted([]) = true
    //   isSorted([7]) = true
    //   isSorted([-4, 0, 3, 3, 9]) = true
    //   isSorted([1, 2, 4, 3]) = false
    //   isSorted([2, 1, 3, 4]) = false
    // then an empty line
    private static void demoIsSorted() {
        int[][] samples = {{}, {7}, {-4, 0, 3, 3, 9}, {1, 2, 4, 3}, {2, 1, 3, 4}};
        for (int[] keys : samples) {
            System.out.println("isSorted(" + Arrays.toString(keys) + ") = " + SortUtils.isSorted(keys));
        }
        System.out.println();
    }

    // Lecture 1.
    // Expected:
    //   swap(0, 2): [30, 20, 10]
    //   swap(1, 1): [30, 20, 10]
    // then an empty line
    private static void demoSwap() {
        int[] keys = {10, 20, 30};
        SortUtils.swap(keys, 0, 2);
        System.out.println("swap(0, 2): " + Arrays.toString(keys));
        SortUtils.swap(keys, 1, 1);
        System.out.println("swap(1, 1): " + Arrays.toString(keys));
        System.out.println();
    }

    // Lecture 2.
    // Expected: "bubble sort", the lines of showSamples, then
    //   random check: 2000 arrays, failures = 0
    //   200000 sorted keys in under 1 second = true
    //   200000 nearly sorted keys in under 1 second = true
    //   200000 equal keys in under 1 second = true
    // then an empty line
    // Sorted keys slow: the swapped flag is missing. Nearly sorted keys slow: a pass with no swap does not stop
    // the sort when an earlier pass had one. Equal keys slow: equal neighbours are being swapped.
    private static void demoBubbleSort() {
        System.out.println("bubble sort");
        showSamples(ComparisonSorts::bubbleSort);
        showRandomCheck(ComparisonSorts::bubbleSort);
        showAdaptive(ComparisonSorts::bubbleSort);
        System.out.println();
    }

    // Lecture 3.
    // Expected: "selection sort", the lines of showSamples, then
    //   random check: 2000 arrays, failures = 0
    // then an empty line
    // No showAdaptive here: selection sort makes all n(n-1)/2 comparisons even when the keys are sorted.
    private static void demoSelectionSort() {
        System.out.println("selection sort");
        showSamples(ComparisonSorts::selectionSort);
        showRandomCheck(ComparisonSorts::selectionSort);
        System.out.println();
    }

    // Lecture 4.
    // Expected: "insertion sort", the lines of showSamples, then
    //   random check: 2000 arrays, failures = 0
    //   200000 sorted keys in under 1 second = true
    //   200000 nearly sorted keys in under 1 second = true
    //   200000 equal keys in under 1 second = true
    // then an empty line
    // Equal keys slow: a key is going past an equal key, so the sort is not stable.
    private static void demoInsertionSort() {
        System.out.println("insertion sort");
        showSamples(ComparisonSorts::insertionSort);
        showRandomCheck(ComparisonSorts::insertionSort);
        showAdaptive(ComparisonSorts::insertionSort);
        System.out.println();
    }

    // Expected, the same for all three sorts:
    //   [] -> []
    //   [7] -> [7]
    //   [2, 1] -> [1, 2]
    //   [8, 5, 7, 3, 2] -> [2, 3, 5, 7, 8]
    //   [1, 2, 3, 4, 5] -> [1, 2, 3, 4, 5]
    //   [5, 4, 3, 2, 1] -> [1, 2, 3, 4, 5]
    //   [4, 1, 4, 1, 4] -> [1, 1, 4, 4, 4]
    //   [0, -5, 9, -1] -> [-5, -1, 0, 9]
    //   [2147483647, 0, -2147483648] -> [-2147483648, 0, 2147483647]
    private static void showSamples(Consumer<int[]> sort) {
        int[][] samples = {
                {}, {7}, {2, 1}, {8, 5, 7, 3, 2}, {1, 2, 3, 4, 5}, {5, 4, 3, 2, 1}, {4, 1, 4, 1, 4}, {0, -5, 9, -1},
                {Integer.MAX_VALUE, 0, Integer.MIN_VALUE}
        };
        for (int[] keys : samples) {
            String before = Arrays.toString(keys);
            sort.accept(keys);
            System.out.println(before + " -> " + Arrays.toString(keys));
        }
    }

    // 2000 random arrays with 0 to 50 keys from -20 to 20, checked against Arrays.sort.
    private static void showRandomCheck(Consumer<int[]> sort) {
        Random random = new Random(42);
        int failures = 0;
        for (int round = 0; round < 2000; round++) {
            int[] keys = random.ints(random.nextInt(51), -20, 21).toArray();
            int[] expected = keys.clone();
            Arrays.sort(expected);
            sort.accept(keys);
            if (!Arrays.equals(keys, expected)) {
                failures++;
            }
        }
        System.out.println("random check: 2000 arrays, failures = " + failures);
    }

    // An adaptive sort needs about n comparisons here (2n for the nearly sorted keys), a few milliseconds.
    // Nearly sorted: only the first two keys are in the wrong order, [1, 0, 2, 3, 4, ...].
    // With n(n-1)/2 = about 20,000,000,000 comparisons it takes many seconds.
    private static void showAdaptive(Consumer<int[]> sort) {
        int[] sorted = new int[200_000];
        for (int i = 0; i < sorted.length; i++) {
            sorted[i] = i;
        }
        int[] nearlySorted = sorted.clone();
        SortUtils.swap(nearlySorted, 0, 1);
        System.out.println("200000 sorted keys in under 1 second = " + isFast(sort, sorted));
        System.out.println("200000 nearly sorted keys in under 1 second = " + isFast(sort, nearlySorted));
        System.out.println("200000 equal keys in under 1 second = " + isFast(sort, new int[200_000]));
    }

    private static boolean isFast(Consumer<int[]> sort, int[] keys) {
        long start = System.nanoTime();
        sort.accept(keys);
        return System.nanoTime() - start < 1_000_000_000L;
    }
}
