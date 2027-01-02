package m35_sorting_techniques;

// Lectures 5 to 7. These sorts never compare two keys with each other: a key, or a digit of it, is used as an index.
// All three sort the caller's array itself, in ascending order. An array with no key stays as it is.
// A negative key throws IllegalArgumentException (see maxKey), and the array is not changed then.
public final class NonComparisonSorts {
    // countSort and binSort need an array with max + 1 places, so they stop at this key. radixSort has no limit.
    public static final int MAX_KEY = 1_000_000;

    private NonComparisonSorts() {
    }

    // Lecture 5 (Count Sort). count[key] says how many times key is in the array.
    // Then go through count from 0 to max and write each key back as often as it was counted.
    //   [3, 1, 3, 0] -> count = [1, 1, 0, 2] -> [0, 1, 3, 3]
    // Use maxKey and checkLimit. Time O(n + max), extra memory O(max).
    // Variables: int max, int[] count, int i (place in keys), int key.
    public static void countSort(int[] keys) {
        if (keys.length == 0) {
            return;
        }
        int max = maxKey(keys);
        checkLimit(max);
        int[] count = new int[max + 1];
        for (int j : keys) {
            count[j]++;
        }
        int i = 0;
        for (int key = 0; key < count.length; key++) {
            while (count[key] != 0) {
                keys[i++] = key;
                count[key]--;
            }
        }
    }

    // Lecture 6 (Bin Sort, also called bucket sort). Same idea, but the keys themselves go into bins 0..max:
    // key 6 goes into bin 6. Then collect the bins.
    // Use maxKey, checkLimit and Bins. Variables: int max, Bins bins.
    public static void binSort(int[] keys) {
        if (keys.length == 0) {
            return;
        }
        int max = maxKey(keys);
        checkLimit(max);
        Bins bins = new Bins(max + 1);
        for (int i : keys) {
            bins.insert(i, i);
        }
        bins.collect(keys);
    }

    // Lecture 7 (Radix Sort). Only 10 bins, one for each digit. One pass per digit of the biggest key: first by
    // the last digit, then by the tens digit, and so on. Collect the bins after every pass.
    //   [237, 146, 259, 348, 152, 163, 235, 48, 36, 62]
    //   place 1:   [152, 62, 163, 235, 146, 36, 237, 348, 48, 259]
    //   place 10:  [235, 36, 237, 146, 348, 48, 152, 259, 62, 163]
    //   place 100: [36, 48, 62, 146, 152, 163, 235, 237, 259, 348]
    // Careful: for a max with 10 digits, place goes past the int range after the last pass.
    // Stops early if the keys are already sorted after a pass.
    // Use maxKey and one Bins object for all passes. Variables: int max, Bins bins, long place, int digit.
    public static void radixSort(int[] keys) {
        if (keys.length == 0) {
            return;
        }
        int max = maxKey(keys);
        Bins bins = new Bins(10);
        long place = 1;
        while (max > 0) {
            for (int i : keys) {
                int digit = (int) (i / place) % 10;
                bins.insert(digit, i);
            }
            bins.collect(keys);
            if (SortUtils.isSorted(keys)) {
                break;
            }
            max /= 10;
            place *= 10;
        }
    }

    // Biggest key. The callers return early for an empty array, so there is at least one key here.
    // Negative key: throw IllegalArgumentException("key must not be negative: " + key).
    // Variables: int max.
    private static int maxKey(int[] keys) {
        int max = keys[0];
        for (int i = 0; i < keys.length; i++) {
            if (keys[i] < 0) {
                throw new IllegalArgumentException("key must not be negative: " + keys[i]);
            }
            if (keys[i] > max) {
                max = keys[i];
            }
        }
        return max;
    }

    // max > MAX_KEY throws IllegalArgumentException("key too large: " + max).
    private static void checkLimit(int max) {
        if (max > MAX_KEY) {
            throw new IllegalArgumentException("key too large: " + max);
        }
    }
}
