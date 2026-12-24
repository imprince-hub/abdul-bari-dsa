package m34_hashing_techniques;

// Lecture 7. One key-value pair in a chain of ChainedHashMap.
public class Entry<K, V> {
    public final K key;
    public V value;
    public Entry<K, V> next;

    public Entry(K key, V value) {
        this.key = key;
        this.value = value;
    }
}
