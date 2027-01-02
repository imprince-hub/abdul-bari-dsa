package m35_sorting_techniques;

import java.util.NoSuchElementException;

// Lectures 6 and 7. Bins 0..count-1. Each bin is a linked list used as a queue: insert at the end, delete from
// the front. So keys leave a bin in the order they came in, and that keeps bin sort and radix sort stable.
// first[bin] and last[bin] are both null when the bin is empty.
public class Bins {
    private final Node[] first;
    private final Node[] last;

    public Bins(int count) {
        if (count < 1) {
            throw new IllegalArgumentException("count must be positive: " + count);
        }
        first = new Node[count];
        last = new Node[count];
    }

    public boolean isEmpty(int bin) {
        return first[bin] == null;
    }

    // Add key at the end of the bin, O(1) with last[bin].
    // Variables: Node node.
    public void insert(int bin, int key) {
        Node node = new Node(key);
        if (isEmpty(bin)) {
            first[bin] = node;
        } else {
            last[bin].next = node;
        }
        last[bin] = node;
    }

    // Remove the first key of the bin and return it.
    // Empty bin: throw NoSuchElementException("bin is empty: " + bin).
    // Careful: when the only node leaves, last[bin] still points to it.
    // Variables: int key.
    public int delete(int bin) {
        if (isEmpty(bin)) {
            throw new NoSuchElementException("bin is empty: " + bin);
        }
        int key = first[bin].key;
        first[bin] = first[bin].next;
        if (isEmpty(bin)) {
            last[bin] = null;
        }
        return key;
    }

    // Empty all the bins into keys, bin 0 first, from index 0 on. All bins are empty afterwards.
    // keys has exactly as many places as there are keys in the bins.
    // Variables: int i (place in keys), int bin.
    public void collect(int[] keys) {
        int i = 0;
        for (int bin = 0; bin < first.length; bin++) {
            while (!isEmpty(bin)) {
                keys[i] = delete(bin);
                i++;
            }
        }
    }
}
