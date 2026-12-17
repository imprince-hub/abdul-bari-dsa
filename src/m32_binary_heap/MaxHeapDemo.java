package m32_binary_heap;

import java.util.Arrays;
import java.util.Collections;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Random;

public class MaxHeapDemo {
    public static void main(String[] args) {
        demoInsertSteps();
        demoGenerate();
        demoPeek();
        demoLargeHeaps();
        demoRandomCheck();
        demoDeleteSteps();
        demoDeleteAll();
        demoDeleteLarge();
        demoDeleteRandomCheck();
        demoHeapSort();
        demoHeapSortLarge();
        demoHeapSortRandomCheck();
        demoHeapify();
        demoHeapifyLarge();
        demoHeapifyRandomCheck();
    }

    // Lectures 2 and 3. Starts with new MaxHeap() and inserts 30, 20, 15, 5, 10, 12, 6, 40, 35, 15, 1 in that order.
    // After each insert print the heap with toArray, like "insert(30): [30]". Expected:
    //   insert(30): [30]
    //   insert(20): [30, 20]
    //   insert(15): [30, 20, 15]
    //   insert(5): [30, 20, 15, 5]
    //   insert(10): [30, 20, 15, 5, 10]
    //   insert(12): [30, 20, 15, 5, 10, 12]
    //   insert(6): [30, 20, 15, 5, 10, 12, 6]
    //   insert(40): [40, 30, 15, 20, 10, 12, 6, 5]
    //   insert(35): [40, 35, 15, 30, 10, 12, 6, 5, 20]
    //   insert(15): [40, 35, 15, 30, 15, 12, 6, 5, 20, 10]
    //   insert(1): [40, 35, 15, 30, 15, 12, 6, 5, 20, 10, 1]
    // The first 7 keys never move: that is the lecture's heap. 40 is the lecture's example: it moves up 3 levels,
    // from a leaf to root. 35 moves up 2 levels and stops below 40. The second 15 moves up 1 level (past 10).
    // 1 is the 11th key, so the array (10 places) grows before it goes in; 1 does not move.
    // Then print "size = 11, height = 4, isValidHeap = true", then display():
    //   level 1: 40
    //   level 2: 35 15
    //   level 3: 30 15 12 6
    //   level 4: 5 20 10 1
    // then an empty line
    private static void demoInsertSteps() {
        MaxHeap heap = new MaxHeap();
        int[] keys = {30, 20, 15, 5, 10, 12, 6, 40, 35, 15, 1};
        for (int key : keys) {
            heap.insert(key);
            System.out.println("insert(" + key + "): " + Arrays.toString(heap.toArray()));
        }
        System.out.println("size = " + heap.size() + ", height = " + heap.height()
                + ", isValidHeap = " + heap.isValidHeap());
        heap.display();
        System.out.println();
    }

    // Lecture 4. Calls showHeap for each array (expected heap and height below each one):
    // 1. {10, 20, 30, 25, 5, 40, 35}: the lecture's example, heap [40, 25, 35, 10, 5, 20, 30], height 3
    // 2. {10, 20, 30, 40, 50}: ascending is the worst case, every new key is the biggest so far and moves up to root.
    //    heap [50, 40, 20, 10, 30], height 3
    // 3. {50, 40, 30, 20, 10}: descending is already a max heap, the best case, no key moves.
    //    heap [50, 40, 30, 20, 10], height 3
    // 4. {5, 5, 5}: duplicates are all kept, heap [5, 5, 5], size 3, height 2
    // 5. {0, -5, 5, -10, Integer.MIN_VALUE, Integer.MAX_VALUE}: negatives and the int limits,
    //    heap [2147483647, -5, 5, -10, -2147483648, 0], height 3
    // 6. {7}: heap [7], size 1, height 1
    // 7. {}: heap [], size 0, height 0, display() prints nothing
    // For every array, "isValidHeap", "keys unchanged" and "same as insert" are all true.
    // Then new MaxHeap(null): catch the NullPointerException here in the demo and print
    // "keys = null: NullPointerException: keys must not be null"
    // then an empty line
    private static void demoGenerate() {
        showHeap(new int[]{10, 20, 30, 25, 5, 40, 35});
        showHeap(new int[]{10, 20, 30, 40, 50});
        showHeap(new int[]{50, 40, 30, 20, 10});
        showHeap(new int[]{5, 5, 5});
        showHeap(new int[]{0, -5, 5, -10, Integer.MIN_VALUE, Integer.MAX_VALUE});
        showHeap(new int[]{7});
        showHeap(new int[]{});
        try {
            new MaxHeap(null);
        } catch (NullPointerException e) {
            System.out.println("keys = null: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        System.out.println();
    }

    // prints "keys = [...]" (Arrays.toString), keeps keys.clone(), builds new MaxHeap(keys), then prints
    // on separate lines:
    //   "heap = [...]" (toArray)
    //   "size = x, height = h, isValidHeap = true"
    //   "keys unchanged = true" (Arrays.equals with the clone)
    //   "same as insert = true" (Arrays.equals of toArray() and buildByInsert(keys).toArray())
    // then display(), then an empty line
    private static void showHeap(int[] keys) {
        System.out.println("keys = " + Arrays.toString(keys));
        int[] original = keys.clone();
        MaxHeap heap = new MaxHeap(keys);
        System.out.println("heap = " + Arrays.toString(heap.toArray()));
        System.out.println("size = " + heap.size() + ", height = " + heap.height()
                + ", isValidHeap = " + heap.isValidHeap());
        System.out.println("keys unchanged = " + Arrays.equals(keys, original));
        System.out.println("same as insert = " + Arrays.equals(heap.toArray(), buildByInsert(keys).toArray()));
        heap.display();
        System.out.println();
    }

    // returns new MaxHeap() after insert(key) for every key, in order
    private static MaxHeap buildByInsert(int[] keys) {
        MaxHeap heap = new MaxHeap();
        for (int key : keys) {
            heap.insert(key);
        }
        return heap;
    }

    // Lecture 1. Builds the lecture's heap new MaxHeap(new int[]{10, 20, 30, 25, 5, 40, 35}) and prints:
    //   "peek = 40, size = 7" (peek does not remove the key)
    // Then insert(50) and insert(45), printing after each one:
    //   "after insert(50): peek = 50, size = 8"
    //   "after insert(45): peek = 50, size = 9" (45 is not the biggest, so peek does not change)
    // Then an empty heap, new MaxHeap(). Print "empty heap: isEmpty = true, size = 0, height = 0, toArray = []",
    // then call peek and catch the exception here in the demo:
    //   "peek on empty heap: NoSuchElementException: heap is empty"
    // then an empty line
    private static void demoPeek() {
        MaxHeap heap = new MaxHeap(new int[]{10, 20, 30, 25, 5, 40, 35});
        System.out.println("peek = " + heap.peek() + ", size = " + heap.size());
        heap.insert(50);
        System.out.println("after insert(50): peek = " + heap.peek() + ", size = " + heap.size());
        heap.insert(45);
        System.out.println("after insert(45): peek = " + heap.peek() + ", size = " + heap.size());
        MaxHeap empty = new MaxHeap();
        System.out.println("empty heap: isEmpty = " + empty.isEmpty() + ", size = " + empty.size()
                + ", height = " + empty.height() + ", toArray = " + Arrays.toString(empty.toArray()));
        try {
            empty.peek();
        } catch (NoSuchElementException e) {
            System.out.println("peek on empty heap: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        System.out.println();
    }

    // Lectures 2 to 4. Two large heaps. Do not print the arrays.
    // 1. new MaxHeap(rangeArray(1_000_000)): ascending input, the worst case for the build (every key moves up
    //    to root). Print:
    //    "1000000 ascending keys, constructor: size = 1000000, height = 20, peek = 1000000, isValidHeap = true"
    // 2. new MaxHeap(), then insert every key of shuffledRange(1_000_000, 32) in order (the array grows from
    //    10 places to 1,000,000 places on the way). Print:
    //    "1000000 shuffled keys, insert: size = 1000000, height = 20, peek = 1000000, isValidHeap = true"
    // A heap is complete, so it is always as short as possible (20 levels hold up to 2^20 - 1 = 1,048,575 keys)
    // without any rotation, unlike AVL.
    // then an empty line
    private static void demoLargeHeaps() {
        showLargeHeap("1000000 ascending keys, constructor", new MaxHeap(rangeArray(1_000_000)));
        MaxHeap shuffled = new MaxHeap();
        for (int key : shuffledRange(1_000_000, 32)) {
            shuffled.insert(key);
        }
        showLargeHeap("1000000 shuffled keys, insert", shuffled);
        System.out.println();
    }

    // prints "<label>: size = x, height = h, peek = p, isValidHeap = true" on one line
    private static void showLargeHeap(String label, MaxHeap heap) {
        System.out.println(label + ": size = " + heap.size() + ", height = " + heap.height()
                + ", peek = " + heap.peek() + ", isValidHeap = " + heap.isValidHeap());
    }

    // Lectures 1 to 4. Compares with java.util.PriorityQueue<Integer> made with Collections.reverseOrder(),
    // which is Java's own max heap, on 2000 random arrays from new Random(33).
    // Each round: n = random.nextInt(50) (0 to 49 keys), each key random.nextInt(201) - 100 (-100 to 100, so many
    // duplicates). Build one heap with the constructor and one with buildByInsert, and add every key to the
    // PriorityQueue. The round fails if any of these is false:
    //   both heaps pass isValidHeap
    //   the two toArray results are equal (Arrays.equals)
    //   size equals the PriorityQueue's size
    //   peek equals the PriorityQueue's peek (only when n > 0)
    //   toArray sorted equals keys sorted (the heap holds exactly the same keys, duplicates included)
    // Do not compare toArray with the PriorityQueue's own order: different valid heaps can hold the same keys.
    // Print "2000 random heaps: 0 failures".
    private static void demoRandomCheck() {
        Random random = new Random(33);
        int failures = 0;
        for (int round = 0; round < 2000; round++) {
            int n = random.nextInt(50);
            int[] keys = new int[n];
            for (int i = 0; i < n; i++) {
                keys[i] = random.nextInt(201) - 100;
            }
            if (!matchesPriorityQueue(keys)) {
                failures++;
            }
        }
        System.out.println("2000 random heaps: " + failures + " failures");
    }

    // one round of demoRandomCheck: true only if every check listed above passes for these keys
    private static boolean matchesPriorityQueue(int[] keys) {
        MaxHeap built = new MaxHeap(keys);
        MaxHeap inserted = buildByInsert(keys);
        PriorityQueue<Integer> queue = new PriorityQueue<>(Collections.reverseOrder());
        for (int key : keys) {
            queue.add(key);
        }
        if (!built.isValidHeap() || !inserted.isValidHeap()) {
            return false;
        }
        if (!Arrays.equals(built.toArray(), inserted.toArray())) {
            return false;
        }
        if (built.size() != queue.size()) {
            return false;
        }
        if (keys.length > 0 && built.peek() != queue.peek()) {
            return false;
        }
        int[] heapKeys = built.toArray();
        int[] sortedKeys = keys.clone();
        Arrays.sort(heapKeys);
        Arrays.sort(sortedKeys);
        return Arrays.equals(heapKeys, sortedKeys);
    }

    // Lectures 5 and 6. Builds new MaxHeap(new int[]{50, 30, 20, 15, 10, 8, 16}) (already a max heap, so nothing
    // moves) and prints "heap = [50, 30, 20, 15, 10, 8, 16]". Then calls deleteMax until the heap is empty.
    // After each call print the returned key and the heap. Expected:
    //   deleteMax() = 50, heap = [30, 16, 20, 15, 10, 8]
    //   deleteMax() = 30, heap = [20, 16, 8, 15, 10]
    //   deleteMax() = 20, heap = [16, 15, 8, 10]
    //   deleteMax() = 16, heap = [15, 10, 8]
    //   deleteMax() = 15, heap = [10, 8]
    //   deleteMax() = 10, heap = [8]
    //   deleteMax() = 8, heap = []
    // First delete: 16 (the last key) goes to root. Its children are 30 and 20; 30 is the bigger one and bigger
    // than 16, so 30 moves up. At index 2 the children are 15 and 10; 15 is not bigger than 16, so 16 stops there.
    // The keys come out in descending order: that is the idea behind heap sort (lectures 7 and 8).
    // Then call deleteMax on the empty heap and catch the exception here in the demo:
    //   "deleteMax on empty heap: NoSuchElementException: heap is empty"
    // then an empty line
    private static void demoDeleteSteps() {
        MaxHeap heap = new MaxHeap(new int[]{50, 30, 20, 15, 10, 8, 16});
        System.out.println("heap = " + Arrays.toString(heap.toArray()));
        while (!heap.isEmpty()) {
            int max = heap.deleteMax();
            System.out.println("deleteMax() = " + max + ", heap = " + Arrays.toString(heap.toArray()));
        }
        try {
            heap.deleteMax();
        } catch (NoSuchElementException e) {
            System.out.println("deleteMax on empty heap: NoSuchElementException: " + e.getMessage());
        }
        System.out.println();
    }

    // Lectures 5 and 6. Calls showDeleteAll for each array (expected "deleted" line below each one):
    // 1. {10, 20, 30, 25, 5, 40, 35}: deleted = [40, 35, 30, 25, 20, 10, 5]
    // 2. {5, 5, 5}: duplicates, deleted = [5, 5, 5]
    // 3. {0, -5, 5, -10, Integer.MIN_VALUE, Integer.MAX_VALUE}: deleted = [2147483647, 5, 0, -5, -10, -2147483648]
    // 4. {7}: deleted = [7]
    // 5. {}: deleted = []
    // For every array the other three lines print true.
    private static void demoDeleteAll() {
        showDeleteAll(new int[]{10, 20, 30, 25, 5, 40, 35});
        showDeleteAll(new int[]{5, 5, 5});
        showDeleteAll(new int[]{0, -5, 5, -10, Integer.MIN_VALUE, Integer.MAX_VALUE});
        showDeleteAll(new int[]{7});
        showDeleteAll(new int[]{});
    }

    // prints "keys = [...]" and builds new MaxHeap(keys). Then calls deleteMax n times (n = size() before the loop),
    // keeping the returned keys in an int[] deleted, in order, and checking isValidHeap after every delete.
    // Then prints on separate lines:
    //   "deleted = [...]"
    //   "same as keys sorted descending = true" (compare with a sorted copy of keys, read from the end)
    //   "valid after every delete = true"
    //   "isEmpty = true"
    // then an empty line
    private static void showDeleteAll(int[] keys) {
        System.out.println("keys = " + Arrays.toString(keys));
        MaxHeap heap = new MaxHeap(keys);
        int n = heap.size();
        int[] deleted = new int[n];
        boolean validAfterEvery = true;
        for (int i = 0; i < n; i++) {
            deleted[i] = heap.deleteMax();
            if (!heap.isValidHeap()) {
                validAfterEvery = false;
            }
        }
        int[] sorted = keys.clone();
        Arrays.sort(sorted);
        boolean sameAsDescending = true;
        for (int i = 0; i < n; i++) {
            if (deleted[i] != sorted[n - 1 - i]) {
                sameAsDescending = false;
            }
        }
        System.out.println("deleted = " + Arrays.toString(deleted));
        System.out.println("same as keys sorted descending = " + sameAsDescending);
        System.out.println("valid after every delete = " + validAfterEvery);
        System.out.println("isEmpty = " + heap.isEmpty());
        System.out.println();
    }

    // Lectures 5 and 6. Builds new MaxHeap(shuffledRange(1_000_000, 34)), then calls deleteMax 1,000,000 times.
    // Do not print the keys. Check that delete number i (counting from 0) returns 1000000 - i, then print:
    //   "1000000 deletes: order 1000000 down to 1 = true, isEmpty = true"
    // then an empty line
    private static void demoDeleteLarge() {
        int n = 1_000_000;
        MaxHeap heap = new MaxHeap(shuffledRange(n, 34));
        boolean inOrder = true;
        for (int i = 0; i < n; i++) {
            if (heap.deleteMax() != n - i) {
                inOrder = false;
            }
        }
        System.out.println(n + " deletes: order " + n + " down to 1 = " + inOrder + ", isEmpty = " + heap.isEmpty());
        System.out.println();
    }

    // Lectures 5 and 6. 2000 random rounds of insert and deleteMax mixed, all from one new Random(35),
    // each checked by insertDeleteRoundPasses. Print "2000 random rounds of insert and deleteMax: 0 failures".
    private static void demoDeleteRandomCheck() {
        Random random = new Random(35);
        int failures = 0;
        for (int round = 0; round < 2000; round++) {
            if (!insertDeleteRoundPasses(random)) {
                failures++;
            }
        }
        System.out.println("2000 random rounds of insert and deleteMax: " + failures + " failures");
    }

    // One round: new MaxHeap() and a java.util.PriorityQueue<Integer> made with Collections.reverseOrder(),
    // then 100 steps. Each step: if random.nextInt(3) == 0, delete: when the queue is empty, deleteMax must throw
    // NoSuchElementException; otherwise deleteMax must return the same key as queue.poll(). Else insert
    // random.nextInt(101) - 50 (-50 to 50) into both. After every step isValidHeap must be true and size() must
    // equal queue.size(). Returns false at the first check that fails.
    private static boolean insertDeleteRoundPasses(Random random) {
        MaxHeap heap = new MaxHeap();
        PriorityQueue<Integer> queue = new PriorityQueue<>(Collections.reverseOrder());
        for (int step = 0; step < 100; step++) {
            if (random.nextInt(3) == 0) {
                if (queue.isEmpty()) {
                    try {
                        heap.deleteMax();
                        return false;
                    } catch (NoSuchElementException e) {
                        // expected: deleteMax on an empty heap must throw
                    }
                } else if (heap.deleteMax() != queue.poll()) {
                    return false;
                }
            } else {
                int key = random.nextInt(101) - 50;
                heap.insert(key);
                queue.add(key);
            }
            if (!heap.isValidHeap() || heap.size() != queue.size()) {
                return false;
            }
        }
        return true;
    }

    // From m31 (copied). Returns {1, 2, ..., n}; n = 0 gives {}
    private static int[] rangeArray(int n) {
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = i + 1;
        }
        return values;
    }

    // From m31 (copied). Returns {1, 2, ..., n} in a random order, shuffled with new Random(seed) (Fisher-Yates),
    // so every run gives the same order; n = 0 gives {}
    private static int[] shuffledRange(int n, long seed) {
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = i + 1;
        }
        Random random = new Random(seed);
        for (int i = n - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temp = values[i];
            values[i] = values[j];
            values[j] = temp;
        }
        return values;
    }

    // Lectures 7 and 8. Calls showHeapSort for each array (expected "sorted" line below each one):
    // 1. {10, 20, 15, 30, 40}: sorted = [10, 15, 20, 30, 40]
    // 2. {50, 30, 20, 15, 10, 8, 16}: sorted = [8, 10, 15, 16, 20, 30, 50]
    // 3. {5, 5, 5}: duplicates, sorted = [5, 5, 5]
    // 4. {0, -5, 5, -10, Integer.MIN_VALUE, Integer.MAX_VALUE}: sorted = [-2147483648, -10, -5, 0, 5, 2147483647]
    // 5. {1, 2, 3, 4, 5}: already sorted, sorted = [1, 2, 3, 4, 5]
    // 6. {5, 4, 3, 2, 1}: reverse sorted, sorted = [1, 2, 3, 4, 5]
    // 7. {7}: sorted = [7]
    // 8. {}: sorted = []
    // For every array the "same as Arrays.sort" line prints true.
    // Then call MaxHeap.heapSort(null) and catch the exception here in the demo:
    //   "heapSort(null): NullPointerException: keys must not be null"
    // then an empty line
    private static void demoHeapSort() {
        showHeapSort(new int[]{10, 20, 15, 30, 40});
        showHeapSort(new int[]{50, 30, 20, 15, 10, 8, 16});
        showHeapSort(new int[]{5, 5, 5});
        showHeapSort(new int[]{0, -5, 5, -10, Integer.MIN_VALUE, Integer.MAX_VALUE});
        showHeapSort(new int[]{1, 2, 3, 4, 5});
        showHeapSort(new int[]{5, 4, 3, 2, 1});
        showHeapSort(new int[]{7});
        showHeapSort(new int[]{});
        try {
            MaxHeap.heapSort(null);
        } catch (NullPointerException e) {
            System.out.println("heapSort(null): NullPointerException: " + e.getMessage());
        }
        System.out.println();
    }

    // prints "keys = [...]", keeps a copy sorted with Arrays.sort, calls MaxHeap.heapSort(keys), then prints:
    //   "sorted = [...]"
    //   "same as Arrays.sort = true"
    // then an empty line
    private static void showHeapSort(int[] keys) {
        System.out.println("keys = " + Arrays.toString(keys));
        int[] expected = keys.clone();
        Arrays.sort(expected);
        MaxHeap.heapSort(keys);
        System.out.println("sorted = " + Arrays.toString(keys));
        System.out.println("same as Arrays.sort = " + Arrays.equals(keys, expected));
        System.out.println();
    }

    // Lectures 7 and 8. Sorts shuffledRange(1_000_000, 36) with MaxHeap.heapSort. Do not print the keys.
    // Check that keys[i] == i + 1 for every i, then print:
    //   "heapSort of 1000000 shuffled keys: 1 to 1000000 in order = true"
    // then an empty line
    private static void demoHeapSortLarge() {
        int n = 1_000_000;
        int[] keys = shuffledRange(n, 36);
        MaxHeap.heapSort(keys);
        boolean inOrder = true;
        for (int i = 0; i < n; i++) {
            if (keys[i] != i + 1) {
                inOrder = false;
            }
        }
        System.out.println("heapSort of " + n + " shuffled keys: 1 to " + n + " in order = " + inOrder);
        System.out.println();
    }

    // Lectures 7 and 8. 2000 random arrays from one new Random(37). Each array has length random.nextInt(50)
    // (so 0 to 49, empty included) and keys random.nextInt(201) - 100 (so -100 to 100, many duplicates).
    // Sort a copy with Arrays.sort and the array with MaxHeap.heapSort, compare with Arrays.equals.
    // Print "2000 random arrays: heapSort matches Arrays.sort, 0 failures", then an empty line
    private static void demoHeapSortRandomCheck() {
        Random random = new Random(37);
        int failures = 0;
        for (int round = 0; round < 2000; round++) {
            int[] keys = new int[random.nextInt(50)];
            for (int i = 0; i < keys.length; i++) {
                keys[i] = random.nextInt(201) - 100;
            }
            int[] expected = keys.clone();
            Arrays.sort(expected);
            MaxHeap.heapSort(keys);
            if (!Arrays.equals(keys, expected)) {
                failures++;
            }
        }
        System.out.println("2000 random arrays: heapSort matches Arrays.sort, " + failures + " failures");
        System.out.println();
    }

    // Lectures 9 and 10. Calls showHeapify for each array (expected heapify and create lines below each one):
    // 1. {10, 20, 15, 12, 40, 25, 18}: the lecture's example
    //      heapify = [40, 20, 25, 12, 10, 15, 18]
    //      create  = [40, 20, 25, 10, 12, 15, 18]
    // 2. {5, 10, 30, 20, 35, 40, 15}
    //      heapify = [40, 35, 30, 20, 10, 5, 15]
    //      create  = [40, 30, 35, 5, 20, 10, 15]
    // 3. {1, 2, 3, 4, 5}: heapify = [5, 4, 3, 1, 2], create = [5, 4, 2, 1, 3]
    // 4. {5, 4, 3, 2, 1}: already a max heap, both = [5, 4, 3, 2, 1] (no key moves)
    // 5. {5, 5, 5}: both = [5, 5, 5]
    // 6. {0, -5, 5, -10, Integer.MIN_VALUE, Integer.MAX_VALUE}: both = [2147483647, -5, 5, -10, -2147483648, 0]
    // 7. {7}: both = [7]
    // 8. {}: both = []
    // For every array both isValidHeap lines print true, and "keys unchanged" prints true.
    // Then call MaxHeap.heapify(null) and catch the exception here in the demo:
    //   "heapify(null): NullPointerException: keys must not be null"
    // then an empty line
    private static void demoHeapify() {
        showHeapify(new int[]{10, 20, 15, 12, 40, 25, 18});
        showHeapify(new int[]{5, 10, 30, 20, 35, 40, 15});
        showHeapify(new int[]{1, 2, 3, 4, 5});
        showHeapify(new int[]{5, 4, 3, 2, 1});
        showHeapify(new int[]{5, 5, 5});
        showHeapify(new int[]{0, -5, 5, -10, Integer.MIN_VALUE, Integer.MAX_VALUE});
        showHeapify(new int[]{7});
        showHeapify(new int[]{});
        try {
            MaxHeap.heapify(null);
        } catch (NullPointerException e) {
            System.out.println("heapify(null): NullPointerException: " + e.getMessage());
        }
        System.out.println();
    }

    // prints "keys = [...]", then builds MaxHeap.heapify(keys) and new MaxHeap(keys) and prints:
    //   "heapify = [...], isValidHeap = true"
    //   "create  = [...], isValidHeap = true"
    //   "keys unchanged = true" (compare keys with a clone taken before)
    // then an empty line
    private static void showHeapify(int[] keys) {
        System.out.println("keys = " + Arrays.toString(keys));
        int[] before = keys.clone();
        MaxHeap heapified = MaxHeap.heapify(keys);
        MaxHeap created = new MaxHeap(keys);
        System.out.println("heapify = " + Arrays.toString(heapified.toArray())
                + ", isValidHeap = " + heapified.isValidHeap());
        System.out.println("create  = " + Arrays.toString(created.toArray())
                + ", isValidHeap = " + created.isValidHeap());
        System.out.println("keys unchanged = " + Arrays.equals(keys, before));
        System.out.println();
    }

    // Lectures 9 and 10. heapify on rangeArray(1_000_000) (ascending, the worst order for a max heap: every key
    // that has a child must move down) and on shuffledRange(1_000_000, 38). For each print one line:
    //   "heapify of 1000000 ascending keys: size = 1000000, height = 20, peek = 1000000, isValidHeap = true"
    //   "heapify of 1000000 shuffled keys: size = 1000000, height = 20, peek = 1000000, isValidHeap = true"
    // then an empty line
    private static void demoHeapifyLarge() {
        int n = 1_000_000;
        showHeapifyLarge("ascending", MaxHeap.heapify(rangeArray(n)));
        showHeapifyLarge("shuffled", MaxHeap.heapify(shuffledRange(n, 38)));
        System.out.println();
    }

    // prints one line for demoHeapifyLarge, like
    //   "heapify of 1000000 ascending keys: size = 1000000, height = 20, peek = 1000000, isValidHeap = true"
    private static void showHeapifyLarge(String label, MaxHeap heap) {
        System.out.println("heapify of " + heap.size() + " " + label + " keys: size = " + heap.size()
                + ", height = " + heap.height() + ", peek = " + heap.peek()
                + ", isValidHeap = " + heap.isValidHeap());
    }

    // Lectures 9 and 10. 2000 random arrays from one new Random(39), same shape as demoHeapSortRandomCheck
    // (length random.nextInt(50), keys random.nextInt(201) - 100). For each array, h = MaxHeap.heapify(keys):
    // a failure is isValidHeap() false, or the sorted toArray() not equal to the sorted keys (a key lost or added).
    // Print "2000 random arrays: heapify gives a valid heap with the same keys, 0 failures"
    private static void demoHeapifyRandomCheck() {
        Random random = new Random(39);
        int failures = 0;
        for (int round = 0; round < 2000; round++) {
            int[] keys = new int[random.nextInt(50)];
            for (int i = 0; i < keys.length; i++) {
                keys[i] = random.nextInt(201) - 100;
            }
            MaxHeap heap = MaxHeap.heapify(keys);
            int[] heapKeys = heap.toArray();
            int[] expected = keys.clone();
            Arrays.sort(heapKeys);
            Arrays.sort(expected);
            if (!heap.isValidHeap() || !Arrays.equals(heapKeys, expected)) {
                failures++;
            }
        }
        System.out.println("2000 random arrays: heapify gives a valid heap with the same keys, " + failures + " failures");
    }
}
