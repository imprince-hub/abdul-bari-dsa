package m34_hashing_techniques;

// Lecture 5 (Linear Probing), closed hashing. All keys live in the array itself.
// On a collision try the next slot, going around the end: h'(key) = (h(key) + i) mod capacity, i = 0, 1, 2, ...
// h(key) = HashFunctions.modulo(key, keys.length). An empty slot is null (Integer, not int, so 0 is a normal key).
// Keep the loading factor at 0.5 or less for speed. This class does not force it: it works until it is full.
public class LinearProbingHashTable implements HashTable {
    private final Integer[] keys;
    private int size;

    public LinearProbingHashTable(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be positive: " + capacity);
        }
        keys = new Integer[capacity];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public int capacity() {
        return keys.length;
    }

    // Probe until an empty slot (put the key there) or the key itself (return false).
    // All slots tried and neither found: throw IllegalStateException("table is full").
    // So inserting a key that is already in a full table returns false, it does not throw.
    // Variables: int home, int i, int index.
    @Override
    public boolean insert(int key) {
        int home = HashFunctions.modulo(key, capacity());
        for (int i = 0; i < keys.length; i++) {
            int index = (home + i) % keys.length;
            if (keys[index] == null) {
                keys[index] = key;
                size++;
                return true;
            }
            if (keys[index] == key) {
                return false;
            }
        }
        throw new IllegalStateException("table is full");
    }

    // Use indexOf.
    @Override
    public boolean contains(int key) {
        return indexOf(key) != -1;
    }

    // Just emptying the slot is wrong: a search for a key further on would stop at the hole.
    // So empty the slot, then rehash the keys after it: go on from the next slot until an empty one,
    // and take out and insert again each key on the way.
    // Careful with size: insert adds 1 each time.
    // Variables: int index, int next, int moved.
    @Override
    public boolean delete(int key) {
        int index = indexOf(key);
        if (index == -1) {
            return false;
        }
        keys[index] = null;
        size--;
        int next = (index + 1) % keys.length;
        while (keys[next] != null) {
            int moved = keys[next];
            keys[next] = null;
            size--;
            insert(moved);
            next = (next + 1) % keys.length;
        }
        return true;
    }

    // One line, "_" is an empty slot: [30, _, 23].
    @Override
    public void display() {
        StringBuilder line = new StringBuilder("[");
        for (int i = 0; i < keys.length; i++) {
            if (i > 0) {
                line.append(", ");
            }
            line.append(keys[i] == null ? "_" : keys[i].toString());
        }
        System.out.println(line.append("]"));
    }

    // Slot of key, or -1. Stop at the first empty slot. In a full table there is no empty slot,
    // so also stop after capacity probes.
    private int indexOf(int key) {
        int home = HashFunctions.modulo(key, capacity());
        for (int i = 0; i < keys.length; i++) {
            int index = (home + i) % keys.length;
            if (keys[index] == null) {
                return -1;
            }
            if (keys[index] == key) {
                return index;
            }
        }
        return -1;
    }
}
