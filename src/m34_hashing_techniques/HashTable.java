package m34_hashing_techniques;

// Lectures 4 to 6. A set of int keys (any int, negative too, no duplicates). Implemented by
// ChainingHashTable, LinearProbingHashTable and QuadraticProbingHashTable, so one demo can test all three.
public interface HashTable {
    // Returns false and changes nothing if key is already there.
    boolean insert(int key);

    boolean contains(int key);

    // Returns false and changes nothing if key is not there.
    boolean delete(int key);

    // Number of keys stored now.
    int size();

    // Number of slots in the array.
    int capacity();

    void display();

    // Loading factor = number of keys / number of slots.
    default double loadFactor() {
        return (double) size() / capacity();
    }
}
