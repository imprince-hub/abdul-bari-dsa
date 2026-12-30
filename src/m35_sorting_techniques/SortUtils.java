package m35_sorting_techniques;

// Lecture 1 (Sorting Techniques). Small helpers for the sorts in this folder.
// How the lectures judge a sort: number of comparisons, number of swaps, adaptive or not (less work when the
// keys are already sorted), stable or not (equal keys keep their order), extra memory.
public final class SortUtils {
    private SortUtils() {
    }

    // true if no key is bigger than the key after it. Equal neighbours are fine: [3, 3, 5] is sorted.
    // An array with no key or one key is sorted.
    // Variables: int i.
    public static boolean isSorted(int[] keys) {
        for (int i = keys.length - 1; i > 0; i--) {
            if (keys[i - 1] > keys[i]) {
                return false;
            }
        }
        return true;
    }

    // Exchange keys[i] and keys[j]. i == j is allowed and changes nothing.
    // Variables: int temp.
    public static void swap(int[] keys, int i, int j) {
        int temp = keys[i];
        keys[i] = keys[j];
        keys[j] = temp;
    }
}
