package m34_hashing_techniques;

import java.util.NoSuchElementException;

// Lecture 7 (Map or Dictionaries). Stores key-value pairs, each key once. Same chaining idea as
// ChainingHashTable, with three changes:
//   1. any key type: index = HashFunctions.modulo(key.hashCode(), table.length), compare keys with equals, not ==
//   2. chains are not sorted (a key type may have no order), so a new entry goes at the head of its chain
//   3. the table grows: when size is more than 0.75 * capacity after a put, rehash into double the capacity
// A null key throws NullPointerException("key must not be null") in every method that takes a key.
public class ChainedHashMap<K, V> {
    private static final int INITIAL_CAPACITY = 4;

    private Entry<K, V>[] table;
    private int size;

    public ChainedHashMap() {
        table = newTable(INITIAL_CAPACITY);
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return table.length;
    }

    // Key already there: replace its value and return false. New key: add an entry at the head of the chain,
    // rehash if needed, and return true.
    // A null value throws NullPointerException("value must not be null").
    // Variables: Entry<K, V> entry, int index.
    public boolean put(K key, V value) {
        if (value == null) {
            throw new NullPointerException("value must not be null");
        }
        Entry<K, V> entry = findEntry(key);
        if (entry != null) {
            entry.value = value;
            return false;
        }
        int index = indexFor(key);
        entry = new Entry<>(key, value);
        entry.next = table[index];
        table[index] = entry;
        size++;
        if (size > 0.75 * table.length) {
            rehash();
        }
        return true;
    }

    // Key not there: throw NoSuchElementException("key not found: " + key), do not return null.
    public V get(K key) {
        Entry<K, V> entry = findEntry(key);
        if (entry == null) {
            throw new NoSuchElementException("key not found: " + key);
        }
        return entry.value;
    }

    // Value of key, or defaultValue if key is not there. Useful for counting, see demoWordCount.
    public V getOrDefault(K key, V defaultValue) {
        Entry<K, V> entry = findEntry(key);
        if (entry == null) {
            return defaultValue;
        }
        return entry.value;
    }

    public boolean containsKey(K key) {
        return findEntry(key) != null;
    }

    // Unlinks the entry and returns its value. The table never shrinks.
    // Key not there: throw NoSuchElementException("key not found: " + key).
    // Variables: int index, Entry<K, V> previous, Entry<K, V> current.
    public V remove(K key) {
        if (key == null) {
            throw new NullPointerException("key must not be null");
        }
        int index = indexFor(key);
        Entry<K, V> current = table[index];
        Entry<K, V> previous = null;
        while (current != null && !current.key.equals(key)) {
            previous = current;
            current = current.next;
        }
        if (current == null) {
            throw new NoSuchElementException("key not found: " + key);
        }
        if (previous == null) {
            table[index] = current.next;
        } else {
            previous.next = current.next;
        }
        size--;
        return current.value;
    }

    // One line per slot: "1: 5=five -> 1=one", an empty slot is "0: -".
    public void display() {
        for (int i = 0; i < table.length; i++) {
            StringBuilder line = new StringBuilder(i + ": ");
            if (table[i] == null) {
                line.append("-");
            }
            for (Entry<K, V> entry = table[i]; entry != null; entry = entry.next) {
                line.append(entry.key).append("=").append(entry.value);
                if (entry.next != null) {
                    line.append(" -> ");
                }
            }
            System.out.println(line);
        }
    }

    // The entry of key, or null if it is not there. get, getOrDefault, containsKey and put use it.
    // The null key check goes here.
    private Entry<K, V> findEntry(K key) {
        if (key == null) {
            throw new NullPointerException("key must not be null");
        }
        Entry<K, V> entry = table[indexFor(key)];
        while (entry != null && !entry.key.equals(key)) {
            entry = entry.next;
        }
        return entry;
    }

    // hashCode may be negative, HashFunctions.modulo already handles that.
    private int indexFor(K key) {
        return HashFunctions.modulo(key.hashCode(), table.length);
    }

    // New table with double the capacity; move every entry to its index in the NEW table (the index changes,
    // because capacity changed). Reuse the entries, do not create new ones. size stays the same.
    // Go through the old slots from 0 up and each chain from its head, and put each entry at the head of its
    // new chain.
    // Careful: save entry.next before you change it.
    // Variables: Entry<K, V>[] oldTable, Entry<K, V> entry, Entry<K, V> next, int index.
    private void rehash() {
        Entry<K, V>[] oldTable = table;
        table = newTable(oldTable.length * 2);
        for (int i = 0; i < oldTable.length; i++) {
            Entry<K, V> entry = oldTable[i];
            while (entry != null) {
                Entry<K, V> next = entry.next;
                int index = indexFor(entry.key);
                entry.next = table[index];
                table[index] = entry;
                entry = next;
            }
        }
    }

    // Java cannot create a generic array directly, so this cast is the usual way.
    @SuppressWarnings({"unchecked", "rawtypes"})
    private Entry<K, V>[] newTable(int capacity) {
        return (Entry<K, V>[]) new Entry[capacity];
    }
}
