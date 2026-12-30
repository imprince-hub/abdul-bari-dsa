package m35_sorting_techniques;

// Lectures 2 to 4. Sorts that compare keys with each other. All three sort the caller's array itself, in
// ascending order, with O(1) extra memory. An array with no key or one key stays as it is.
public final class ComparisonSorts {
    private ComparisonSorts() {
    }

    // Lecture 2 (Bubble Sort). In each pass compare neighbours and swap them if they are in the wrong order.
    // The biggest key goes to the end in pass 1, the second biggest in pass 2, so each pass is one shorter.
    //   [8, 5, 7, 3, 2]
    //   pass 1: [5, 7, 3, 2, 8]
    //   pass 2: [5, 3, 2, 7, 8]
    //   pass 3: [3, 2, 5, 7, 8]
    //   pass 4: [2, 3, 5, 7, 8]
    // Make it adaptive: a pass with no swap means the keys are sorted, so stop there.
    // Keep it stable: equal neighbours are not in the wrong order.
    // Use SortUtils.swap. Variables: int passes, int i, int j, boolean swapped.
    public static void bubbleSort(int[] keys) {
        int passes = keys.length - 1;
        for (int i = 0; i < passes; i++) {
            boolean swapped = false;
            for (int j = 0; j < passes - i; j++) {
                if (keys[j] > keys[j + 1]) {
                    SortUtils.swap(keys, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    // Lecture 3 (Selection Sort). In pass i find the smallest key of keys[i..n-1] and swap it into index i.
    // Only one swap per pass, after the search is over.
    //   [8, 6, 3, 2, 5, 4]
    //   i = 0: [2, 6, 3, 8, 5, 4]
    //   i = 1: [2, 3, 6, 8, 5, 4]
    //   i = 2: [2, 3, 4, 8, 5, 6]
    //   i = 3: [2, 3, 4, 5, 8, 6]
    //   i = 4: [2, 3, 4, 5, 6, 8]
    // Use SortUtils.swap. Variables: int i, int j, int minIndex.
    public static void selectionSort(int[] keys) {
        for (int i = 0; i < keys.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < keys.length; j++) {
                if (keys[j] < keys[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                SortUtils.swap(keys, i, minIndex);
            }
        }
    }

    // Lecture 4 (Insertion Sort). keys[0..i-1] is already sorted. Take keys[i] out, shift the bigger keys one
    // place to the right, and put it into the hole. Shift, do not swap.
    //   [8, 5, 7, 3, 2]
    //   i = 1: [5, 8, 7, 3, 2]
    //   i = 2: [5, 7, 8, 3, 2]
    //   i = 3: [3, 5, 7, 8, 2]
    //   i = 4: [2, 3, 5, 7, 8]
    // It is adaptive without a flag. Keep it stable: a key must not go past an equal key.
    // Variables: int i, int j, int key.
    public static void insertionSort(int[] keys) {
        for (int i = 1; i < keys.length; i++) {
            int key = keys[i];
            int j = i - 1;
            while (j >= 0 && keys[j] > key) {
                keys[j + 1] = keys[j];
                j--;
            }
            keys[j + 1] = key;
        }
    }
}
