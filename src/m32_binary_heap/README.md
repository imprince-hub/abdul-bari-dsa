# 32. Binary Heap

Package: `m32_binary_heap` · 12 lectures · 12 done

Put this line at the top of every file in this folder:

```java
package m32_binary_heap;
```

## Introduction to Binary Heap and Basic Operations

- [x] Binary Heap
- [x] Inserting into a Heap
- [x] Inserting into a Heap - Solution
- [x] Generating a Heap

## Deletion and Sorting in Heaps

- [x] Deleting from Heap
- [x] Deleting from Heap - Solution
- [x] Heap Sort
- [x] Heap Sort - Solution

## Heap Operations

- [x] Heapify
- [x] Heapify - Solution
- [x] Priority Queue Using Heap
- [x] Priority Queue Using Heap - Solution

## Code in this folder

| File | What it has |
|------|-------------|
| `MaxHeap.java` | Introduction to Binary Heap and Basic Operations (lectures 1 to 4), code complete. Max heap of `int` keys in array representation: `heap[1..size]` in level order, index 0 never used, lchild at 2i, rchild at 2i+1, parent at i/2 (the m28 formulas). `size` is the number of keys and also the index of the last key. Duplicates allowed. Your code: `parent(i)` (`i / 2`); `growIfFull()` (when `size == heap.length - 1`, replaces `heap` with `Arrays.copyOf(heap, heap.length * 2)`, so a heap from `{}` grows 1, 2, 4, 8; changed the length formula and the copy); `siftUp(index)` (the lecture's Insert loop with a hole, not swaps: the key moves up while it is bigger than its parent, `i > 1` stops at root, strict `>` keeps an equal key below); `insert(key)` (`growIfFull`, key at `++size`, `siftUp(size)`). Also: `peek()` (`NoSuchElementException("heap is empty")` on an empty heap), `height()` (counts levels by walking from the last key up to root with `parent`), `toArray()` (copy of `heap[1..size]`), `isValidHeap()`, `display()` (one line per level), and the constructor `MaxHeap(int[] keys)` (the lecture's create in one array: copy keys into `heap[1..n]`, then `siftUp(i)` for i = 2 to n; `NullPointerException("keys must not be null")` for `null`; gives the same array as inserting one by one). Tested: all expected outputs in the demo, 2000 random heaps against `java.util.PriorityQueue` (0 failures), 1,000,000 ascending, shuffled and descending keys (height 20), `height()` for every size from 0 to 5000. Deleting from Heap (lectures 5 and 6), code complete. Your code: `lchild(i)`, `rchild(i)`, `siftDown(index)` (the lecture's Delete loop with a hole, not swaps: bigger child, lchild wins a tie, `child <= size` so a lone lchild is checked too, strict `>`; takes an index so Heapify can reuse it); `deleteMax()` main steps. Also: `deleteMax()` now throws `NoSuchElementException("heap is empty")` on an empty heap (it returned a stale key and set size to -1), and writes the deleted key into the freed slot `heap[size]` before `size--`, so after n deletes `heap[1..n]` is ascending (ready for heap sort). Tested: all expected outputs in the demo, deletes of one, two (lone lchild) and three keys, negatives, duplicates, `Integer.MIN_VALUE`/`MAX_VALUE`, `siftDown` from a middle index, 1000 random heaps with `isValidHeap` after every delete, 2000 random insert/delete rounds against `java.util.PriorityQueue` (0 failures), 1,000,000 deletes in exact order. Heap Sort (lectures 7 and 8), code complete. Your code: `public static void heapSort(int[] keys)` (the lecture's two phases: create with `new MaxHeap(keys)`, then `deleteMax()` n times, so `heap[1..n]` is ascending; then `System.arraycopy(maxHeap.heap, 1, keys, 0, n)` into the caller's array; `toArray()` would be empty because size is 0, and `keys = ...` would not reach the caller). `null` throws `NullPointerException("keys must not be null")` from the constructor. O(n log n) time for every input, O(n) extra space here (the lecture's in-place version is O(1)). removed an unused `int i, j;` and renamed the local `heap` to `maxHeap`. Tested: duplicates, negatives, `Integer.MIN_VALUE`/`MAX_VALUE`, sorted, reverse sorted, one key, empty, `null`, 2000 random arrays against `Arrays.sort` (0 failures), 1,000,000 shuffled keys. Heapify (lectures 9 and 10), code complete. Your code: `public static MaxHeap heapify(int[] keys)` (the lecture's bottom-up build: new `MaxHeap()`, its `heap` replaced by `new int[n + 1]`, keys copied into `heap[1..n]`, `size = n`, then `siftDown(i)` for i = n/2 down to 1; leaves are skipped because one key is already a heap; no swaps, `siftDown` does the moving). O(n) time, against O(n log n) for the constructor. `null` throws `NullPointerException("keys must not be null")`, `{}` gives an empty heap (no special case). removed an `{}` special case (it returned a fake key 0 with size 1). The caller's array is never changed. The array can differ from the constructor's for the same keys; both are valid. Tested: all expected outputs in the demo, empty heap then `peek`/`deleteMax`/`insert`, 5000 random arrays (valid heap, same keys, `deleteMax` in order, 0 failures), 1,000,000 ascending, descending and shuffled keys (height 20; ascending heapify 3 ms vs constructor 20 ms) |
| `MaxHeapDemo.java` | `main()` calls `demoInsertSteps()`, `demoGenerate()`, `demoPeek()`, `demoLargeHeaps()` and `demoRandomCheck()`, in that order. Expected output is in the comments above each method, and the real output matches it. Helpers: `showHeap(keys)`, `buildByInsert(keys)`, `showLargeHeap(label, heap)` and `matchesPriorityQueue(keys)` (one round of the random check, `new Random(33)`). `rangeArray(n)` and `shuffledRange(n, seed)` are copied from m31. Lectures 5 and 6: `main()` then calls `demoDeleteSteps()`, `demoDeleteAll()` (with `showDeleteAll(keys)`), `demoDeleteLarge()` (1,000,000 shuffled keys, `new Random(34)`) and `demoDeleteRandomCheck()` (with `insertDeleteRoundPasses(random)`, `new Random(35)`). Expected output is in the comments above each method, and the real output matches it. Lectures 7 and 8: `main()` then calls `demoHeapSort()` (with `showHeapSort(keys)`, 8 arrays and `null`), `demoHeapSortLarge()` (1,000,000 shuffled keys, `new Random(36)`) and `demoHeapSortRandomCheck()` (2000 random arrays, `new Random(37)`). Expected output is in the comments above each method, and the real output matches it. Lectures 9 and 10: `main()` then calls `demoHeapify()` (with `showHeapify(keys)`, 8 arrays and `null`, heapify and create side by side), `demoHeapifyLarge()` (with `showHeapifyLarge(label, heap)`, 1,000,000 ascending and shuffled keys, `new Random(38)`) and `demoHeapifyRandomCheck()` (2000 random arrays, `new Random(39)`). Expected output is in the comments above each method, and the real output matches it |
| `MaxPriorityQueue.java` | Priority Queue Using Heap (lectures 11 and 12), code complete. The lecture's version: the number is the priority and a bigger number means a higher priority, so it sits on a max heap. Composition: holds a `private final MaxHeap heap` and passes each call on to it, so no heap code is repeated. Your code: `isEmpty()`, `size()`, `enqueue(key)` (`heap.insert`), `dequeue()` (early `NoSuchElementException("priority queue is empty")`, then `heap.deleteMax()`), `toArray()`. Also: `first()` now checks `isEmpty()` first, so its message is "priority queue is empty" and not MaxHeap's "heap is empty"; `isValidHeap()` written (`heap.isValidHeap()`). enqueue and dequeue O(log n), first O(1); unsorted array would be O(1)/O(n), sorted array O(n)/O(1). Tested: all expected outputs in the demo, empty queue, one key, negatives, `Integer.MIN_VALUE`/`MAX_VALUE`, duplicates, 1,000,000 ascending keys, 2000 random rounds against `java.util.PriorityQueue(Collections.reverseOrder())` (0 failures) |
| `MaxPriorityQueueDemo.java` | `main()` calls `demoEnqueueDequeue()`, `demoEmpty()`, `demoLarge()` and `demoRandomCheck()` (with `randomRoundPasses(random)`, `new Random(40)`). Expected output is in the comments above each method, and the real output matches it |

[Back to all modules](../../README.md)
