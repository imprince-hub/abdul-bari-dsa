package m35_sorting_techniques;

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
        throw new UnsupportedOperationException("TODO: lecture 6");
    }

    // Add key at the end of the bin, O(1) with last[bin].
    // Variables: Node node.
    public void insert(int bin, int key) {
        throw new UnsupportedOperationException("TODO: lecture 6");
    }

    // Remove the first key of the bin and return it.
    // Empty bin: throw NoSuchElementException("bin is empty: " + bin).
    // Careful: when the only node leaves, last[bin] still points to it.
    // Variables: int key.
    public int delete(int bin) {
        throw new UnsupportedOperationException("TODO: lecture 6");
    }

    // Empty all the bins into keys, bin 0 first, from index 0 on. All bins are empty afterwards.
    // keys has exactly as many places as there are keys in the bins.
    // Variables: int i (place in keys), int bin.
    public void collect(int[] keys) {
        throw new UnsupportedOperationException("TODO: lecture 6");
    }
}
