# 35. Sorting Techniques

Package: `m35_sorting_techniques` · 7 lectures · 7 done

Put this line at the top of every file in this folder:

```java
package m35_sorting_techniques;
```

## Basic Sorting Algorithms

- [x] Sorting Techniques
- [x] Bubble Sort
- [x] Selection Sort
- [x] Insertion Sort

## Non-Comparison Based Sorting

- [x] Count Sort
- [x] Bin Sort
- [x] Radix Sort

## Code in this folder

| File | What it has |
|------|-------------|
| `SortUtils.java` | Lecture 1, code complete. `isSorted` (compares only neighbours, n - 1 comparisons, O(n)), `swap` (with `temp`). Tested: empty, one key, duplicates, negatives, `Integer.MIN_VALUE` and `MAX_VALUE`, `swap` with i == j, 5000 random arrays (0 failures) |
| `ComparisonSorts.java` | Lectures 2 to 4. `bubbleSort` code complete: compares neighbours, `swapped` starts as false in each pass, so it stops after a pass with no swap (adaptive), and `>` keeps it stable. At most n(n - 1)/2 comparisons, n - 1 on sorted keys. Tested: every expected output in `ComparisonSortsDemo`, 7000 random arrays (0 failures), 20000 reverse sorted keys, 200000 sorted, nearly sorted and equal keys. `selectionSort` code complete: finds the index of the smallest key of the rest, then at most one swap per pass, so at most n - 1 swaps. Always n(n - 1)/2 comparisons (not adaptive), and not stable. Tested: every expected output in the demo, 7000 random arrays (0 failures), 20000 reverse sorted keys. `insertionSort` code complete: takes `keys[i]` out into `key`, shifts the bigger keys one place to the right, puts `key` into the hole. Adaptive without a flag (n - 1 comparisons on sorted keys), and `>` keeps it stable. Tested: every expected output in the demo, 7000 random arrays (0 failures), 20000 reverse sorted keys, 200000 sorted, nearly sorted and equal keys |
| `NonComparisonSorts.java` | Lectures 5 to 7. `countSort` code complete (keys 0 to 1000000): `count` has max + 1 places, one loop counts the keys, one loop writes them back. O(n + max) time, O(max) extra memory. Helpers `maxKey` (also refuses negative keys) and `checkLimit` complete. Tested: every expected output of the count sort part of `NonComparisonSortsDemo`, empty array, 0, duplicates, negative key, 1000000 and 1000001, `Integer.MAX_VALUE`, 7000 random arrays (0 failures), 1000000 keys. `binSort` code complete (keys 0 to 1000000): `Bins` with max + 1 bins, key k goes into bin k, then `collect`. O(n + max) time. Tested: every expected output of the bin sort part of the demo, 7000 random arrays (0 failures), 1000000 keys. `radixSort` code complete (any key that is not negative): 10 bins, one pass per digit of the biggest key, last digit first, `place` is a `long`, and it stops early if the keys are sorted after a pass. O(d * n) time for d digits. Tested: every expected output of the radix sort part of the demo, 7000 random arrays with keys up to `Integer.MAX_VALUE` (0 failures), 1000000 keys |
| `Node.java` | Lecture 6. Node of the linked list in a bin |
| `Bins.java` | Lectures 6 and 7, code complete. Numbered bins, each one a linked list used as a queue, with `first[bin]` and `last[bin]`: `isEmpty`, `insert` at the end and `delete` from the front (both O(1)), `collect` empties bin 0 first into the array. Tested: every expected output of `demoBins`, 2000 random insert/delete rounds against `ArrayDeque` and 5000 `collect` rounds on the same object (0 failures), 80000 keys in one bin |
| `ComparisonSortsDemo.java` | `main()` for lectures 1 to 4. Expected output is in the comments above each method, in both demos |
| `NonComparisonSortsDemo.java` | `main()` for lectures 5 to 7 |

[Back to all modules](../../README.md)
