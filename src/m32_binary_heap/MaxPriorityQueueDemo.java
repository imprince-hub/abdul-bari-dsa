package m32_binary_heap;

import java.util.Arrays;
import java.util.Collections;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Random;

public class MaxPriorityQueueDemo {
    public static void main(String[] args) {
        demoEnqueueDequeue();
        demoEmpty();
        demoLarge();
        demoRandomCheck();
    }

    // Lectures 11 and 12. new MaxPriorityQueue(), enqueue 8, 6, 3, 10, 5, 4, 9, 10 in that order.
    // After each enqueue print "enqueue(k): " + Arrays.toString(toArray()). Expected:
    //   enqueue(8): [8]
    //   enqueue(6): [8, 6]
    //   enqueue(3): [8, 6, 3]
    //   enqueue(10): [10, 8, 3, 6]
    //   enqueue(5): [10, 8, 3, 6, 5]
    //   enqueue(4): [10, 8, 4, 6, 5, 3]
    //   enqueue(9): [10, 8, 9, 6, 5, 3, 4]
    //   enqueue(10): [10, 10, 9, 8, 5, 3, 4, 6]
    // The second 10 moves up 2 levels and stops below the first 10 (strict >).
    // Then print "first() = 10, size = 8, isValidHeap = true".
    // Then dequeue until empty; after each print "dequeue() = k: " + toArray(). Expected:
    //   dequeue() = 10: [10, 8, 9, 6, 5, 3, 4]
    //   dequeue() = 10: [9, 8, 4, 6, 5, 3]
    //   dequeue() = 9: [8, 6, 4, 3, 5]
    //   dequeue() = 8: [6, 5, 4, 3]
    //   dequeue() = 6: [5, 3, 4]
    //   dequeue() = 5: [4, 3]
    //   dequeue() = 4: [3]
    //   dequeue() = 3: []
    // The keys come out biggest first: 10, 10, 9, 8, 6, 5, 4, 3. That is the priority order.
    // then an empty line
    private static void demoEnqueueDequeue() {
        MaxPriorityQueue queue = new MaxPriorityQueue();
        for (int key : new int[]{8, 6, 3, 10, 5, 4, 9, 10}) {
            queue.enqueue(key);
            System.out.println("enqueue(" + key + "): " + Arrays.toString(queue.toArray()));
        }
        System.out.println("first() = " + queue.first() + ", size = " + queue.size()
                + ", isValidHeap = " + queue.isValidHeap());
        while (!queue.isEmpty()) {
            int key = queue.dequeue();
            System.out.println("dequeue() = " + key + ": " + Arrays.toString(queue.toArray()));
        }
        System.out.println();
    }

    // Lectures 11 and 12. On a new empty queue, call first() and dequeue(), catch each exception in the demo:
    //   "first() on empty: NoSuchElementException: priority queue is empty"
    //   "dequeue() on empty: NoSuchElementException: priority queue is empty"
    // Then enqueue -5, Integer.MIN_VALUE, Integer.MAX_VALUE, 0 and dequeue all four, printing them on one line:
    //   "dequeue order: 2147483647 0 -5 -2147483648"
    // then an empty line
    private static void demoEmpty() {
        MaxPriorityQueue queue = new MaxPriorityQueue();
        try {
            queue.first();
        } catch (NoSuchElementException e) {
            System.out.println("first() on empty: NoSuchElementException: " + e.getMessage());
        }
        try {
            queue.dequeue();
        } catch (NoSuchElementException e) {
            System.out.println("dequeue() on empty: NoSuchElementException: " + e.getMessage());
        }
        for (int key : new int[]{-5, Integer.MIN_VALUE, Integer.MAX_VALUE, 0}) {
            queue.enqueue(key);
        }
        StringBuilder order = new StringBuilder("dequeue order:");
        while (!queue.isEmpty()) {
            order.append(' ').append(queue.dequeue());
        }
        System.out.println(order);
        System.out.println();
    }

    // Lectures 11 and 12. Enqueue 1 to 1,000,000 (ascending, so every key moves up to root), then dequeue
    // all of them and check that they come out 1,000,000, 999,999, ... 1. Print:
    //   "1000000 ascending keys: dequeue gives 1000000 down to 1 in order = true"
    // then an empty line
    private static void demoLarge() {
        int n = 1_000_000;
        MaxPriorityQueue queue = new MaxPriorityQueue();
        for (int key = 1; key <= n; key++) {
            queue.enqueue(key);
        }
        boolean inOrder = true;
        for (int expected = n; expected >= 1; expected--) {
            if (queue.dequeue() != expected) {
                inOrder = false;
            }
        }
        System.out.println(n + " ascending keys: dequeue gives " + n + " down to 1 in order = " + inOrder);
        System.out.println();
    }

    // Lectures 11 and 12. 2000 rounds from one new Random(40). Each round has a new MaxPriorityQueue and a new
    // java.util.PriorityQueue<Integer>(Collections.reverseOrder()) (a max heap) and does 100 steps: if
    // random.nextBoolean(), enqueue random.nextInt(201) - 100 into both, otherwise, if not empty, dequeue from both
    // and compare (MaxPriorityQueue.dequeue with PriorityQueue.poll). Also compare size() after each step.
    // A round fails at the first difference or if isValidHeap() is false.
    // Print "2000 random rounds: MaxPriorityQueue matches java.util.PriorityQueue, 0 failures"
    private static void demoRandomCheck() {
        Random random = new Random(40);
        int failures = 0;
        for (int round = 0; round < 2000; round++) {
            if (!randomRoundPasses(random)) {
                failures++;
            }
        }
        System.out.println("2000 random rounds: MaxPriorityQueue matches java.util.PriorityQueue, "
                + failures + " failures");
    }

    // one round of demoRandomCheck: 100 steps on both queues, false at the first difference
    private static boolean randomRoundPasses(Random random) {
        MaxPriorityQueue queue = new MaxPriorityQueue();
        PriorityQueue<Integer> expected = new PriorityQueue<>(Collections.reverseOrder());
        for (int step = 0; step < 100; step++) {
            if (random.nextBoolean()) {
                int key = random.nextInt(201) - 100;
                queue.enqueue(key);
                expected.add(key);
            } else if (!expected.isEmpty() && queue.dequeue() != expected.poll()) {
                return false;
            }
            if (queue.size() != expected.size() || !queue.isValidHeap()) {
                return false;
            }
        }
        return true;
    }
}
