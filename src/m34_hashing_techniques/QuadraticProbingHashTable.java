package m34_hashing_techniques;

// Lecture 6 (Quadratic Probing), closed hashing. Same as linear probing, but the step grows:
// h'(key) = (h(key) + i * i) mod capacity, i = 0, 1, 2, ... This avoids the long clusters of linear probing.
// h(key) = HashFunctions.modulo(key, keys.length).
// The probes do not reach every slot. A free slot is guaranteed only if capacity is prime and the table is
// at most half full.
// Delete is lazy here: keys that collided are not in neighbouring slots, so the "rehash the next ones" trick
// of LinearProbingHashTable does not work. The slot is marked deleted instead. Three kinds of slot:
//   keys[i] != null                       a key
//   keys[i] == null, deleted[i] == false  never used: a search stops here
//   keys[i] == null, deleted[i] == true   deleted: a search goes on, an insert may reuse it
public class QuadraticProbingHashTable implements HashTable {
    private final Integer[] keys;
    private final boolean[] deleted;
    private int size;

    public QuadraticProbingHashTable(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be positive: " + capacity);
        }
        keys = new Integer[capacity];
        deleted = new boolean[capacity];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public int capacity() {
        return keys.length;
    }

    // First check that the key is not in the table (indexOf). It may be further on, after a deleted slot,
    // so do not put the key in the first free slot before you know that.
    // Then probe again and use the first slot without a key, never used or deleted (set deleted back to false).
    // No such slot in capacity probes: throw IllegalStateException("no free slot for key: " + key).
    // Variables: int home, int i, int index.
    @Override
    public boolean insert(int key) {
        if (indexOf(key) != -1) {
            return false;
        }
        int home = HashFunctions.modulo(key, capacity());
        for (int i = 0; i < keys.length; i++) {
            int index = probe(home, i);
            if (keys[index] == null) {
                keys[index] = key;
                deleted[index] = false;
                size++;
                return true;
            }
        }
        throw new IllegalStateException("no free slot for key: " + key);
    }

    // Use indexOf.
    @Override
    public boolean contains(int key) {
        return indexOf(key) != -1;
    }

    // Lazy delete: empty the slot and mark it deleted. Nothing else moves.
    @Override
    public boolean delete(int key) {
        int index = indexOf(key);
        if (index == -1) {
            return false;
        }
        keys[index] = null;
        deleted[index] = true;
        size--;
        return true;
    }

    // One line, "_" is a never used slot, "x" is a deleted slot: [30, _, x].
    @Override
    public void display() {
        StringBuilder line = new StringBuilder("[");
        for (int i = 0; i < keys.length; i++) {
            if (i > 0) {
                line.append(", ");
            }
            if (keys[i] != null) {
                line.append(keys[i]);
            } else {
                line.append(deleted[i] ? "x" : "_");
            }
        }
        System.out.println(line.append("]"));
    }

    // Slot of key, or -1. Stop at a never used slot, go past a deleted one, give up after capacity probes.
    private int indexOf(int key) {
        int home = HashFunctions.modulo(key, capacity());
        for (int i = 0; i < keys.length; i++) {
            int index = probe(home, i);
            if (keys[index] == null && !deleted[index]) {
                return -1;
            }
            if (keys[index] != null && keys[index].equals(key)) {
                return index;
            }
        }
        return -1;
    }

    // Slot number i of the probe sequence: (home + i * i) mod capacity.
    // Careful: i * i does not fit in an int when i > 46340.
    private int probe(int home, int i) {
        return (int) ((home + (long) i * i) % capacity());
    }
}
