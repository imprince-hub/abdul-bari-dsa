package m34_hashing_techniques;

// Lectures 1 and 2 (Introduction to Hashing, Hashing Technique). Ideal hashing: h(key) = key.
// The key itself is the index, so insert, contains and delete are all O(1) with no collision.
// The price is space: storing only the key 1000000 still needs an array of 1000001. That is why the other
// tables in this folder use h(key) = key mod capacity and then have to handle collisions.
public class DirectAddressTable {
    private final boolean[] present;
    private int size;

    // Keys 0..maxKey are allowed.
    public DirectAddressTable(int maxKey) {
        if (maxKey < 0) {
            throw new IllegalArgumentException("maxKey must not be negative: " + maxKey);
        }
        present = new boolean[maxKey + 1];
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return present.length;
    }

    // Returns false and changes nothing if key is already there.
    // key outside 0..maxKey: IllegalArgumentException from checkKey.
    public boolean insert(int key) {
        checkKey(key);
        if (present[key]) {
            return false;
        }
        present[key] = true;
        size++;
        return true;
    }

    // key outside 0..maxKey: IllegalArgumentException from checkKey.
    public boolean contains(int key) {
        checkKey(key);
        return present[key];
    }

    // Returns false and changes nothing if key is not there.
    // key outside 0..maxKey: IllegalArgumentException from checkKey.
    public boolean delete(int key) {
        checkKey(key);
        if (!present[key]) {
            return false;
        }
        present[key] = false;
        size--;
        return true;
    }

    // key outside 0..maxKey throws IllegalArgumentException("key out of range: " + key).
    private void checkKey(int key) {
        if (key < 0 || key >= present.length) {
            throw new IllegalArgumentException("key out of range: " + key);
        }
    }
}
