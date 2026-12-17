package m32_binary_heap;

import java.util.NoSuchElementException;

// Priority queue of int keys built on MaxHeap, for m32 lectures 11 and 12 (Priority Queue Using Heap).
// The lecture's idea: the number itself is the priority, and a bigger number means a higher priority.
// So the element with the highest priority is the biggest key, and a max heap keeps it at index 1 (the root).
// MaxHeap already has every operation this needs, so this class does not repeat any heap code: it holds a
// MaxHeap and passes each call on to it (composition). Only the names and the empty-queue message change.
// Why a heap and not a plain array (the lecture's comparison):
//   unsorted array: enqueue O(1), dequeue O(n) (search for the biggest, then shift)
//   sorted array:   enqueue O(n) (shift to make room), dequeue O(1)
//   max heap:       enqueue O(log n), dequeue O(log n)
// Duplicates are allowed. Equal keys come out in no fixed order, like java.util.PriorityQueue.
public final class MaxPriorityQueue {
    private final MaxHeap heap;

    public MaxPriorityQueue() {
        heap = new MaxHeap();
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    // Lecture 11. Adds key (bigger = higher priority). One call to MaxHeap.insert.
    // Always succeeds, so no return value and no exception. Time: O(log n).
    public void enqueue(int key) {
        heap.insert(key);
    }

    // Lecture 11. Removes and returns the key with the highest priority, the biggest key. Uses MaxHeap.deleteMax.
    // Empty queue throws NoSuchElementException("priority queue is empty"): check isEmpty() here first, so the
    // message talks about the queue and not about the heap inside it. No fake value like Integer.MIN_VALUE.
    // Time: O(log n).
    public int dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("priority queue is empty");
        }
        return heap.deleteMax();
    }

    // Lecture 11. Returns the biggest key without removing it, O(1). Uses MaxHeap.peek.
    // Same name as first() in m26 ArrayQueue. Empty queue throws NoSuchElementException("priority queue is empty").
    public int first() {
        if (isEmpty()) {
            throw new NoSuchElementException("priority queue is empty");
        }
        return heap.peek();
    }

    // Keys in heap level order (not sorted), from MaxHeap.toArray. Empty queue returns {}.
    public int[] toArray() {
        return heap.toArray();
    }

    // From MaxHeap.isValidHeap. Only the demo uses it, as a test.
    public boolean isValidHeap() {
        return heap.isValidHeap();
    }
}
