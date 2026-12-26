package m34_hashing_techniques;

// Lecture 4 (Chaining), open hashing. table[i] is the head of a linked list with every key whose hash is i.
// Each chain is kept sorted, so a search can stop as soon as it sees a bigger key.
// Index of a key: HashFunctions.modulo(key, table.length). The loading factor may be more than 1.
public class ChainingHashTable implements HashTable {
    private final Node[] table;
    private int size;

    public ChainingHashTable(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be positive: " + capacity);
        }
        table = new Node[capacity];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public int capacity() {
        return table.length;
    }

    // Sorted insert into the chain, like the sorted linked list insert in m18.
    // Two cases: the new node becomes the head of the chain, or it goes after some node.
    // Variables: int index, Node previous, Node current, Node node.
    @Override
    public boolean insert(int key) {
        int index = HashFunctions.modulo(key, capacity());
        Node current = table[index];
        Node previous = null;
        while (current != null && current.key < key) {
            previous = current;
            current = current.next;
        }
        if (current != null && current.key == key) {
            return false;
        }
        Node node = new Node(key);
        node.next = current;
        if (previous == null) {
            table[index] = node;
        } else {
            previous.next = node;
        }
        size++;
        return true;
    }

    // Walk only the chain of key's index. Stop early at the first bigger key.
    @Override
    public boolean contains(int key) {
        int index = HashFunctions.modulo(key, capacity());
        Node current = table[index];
        while (current != null && current.key < key) {
            current = current.next;
        }
        return current != null && current.key == key;
    }

    // Same two cases as insert: the node is the head of the chain, or it is after some node.
    // Variables: int index, Node previous, Node current.
    @Override
    public boolean delete(int key) {
        int index = HashFunctions.modulo(key, capacity());
        Node current = table[index];
        Node previous = null;
        while (current != null && current.key < key) {
            previous = current;
            current = current.next;
        }
        if (current == null || current.key != key) {
            return false;
        }
        if (previous == null) {
            table[index] = current.next;
        } else {
            previous.next = current.next;
        }
        size--;
        return true;
    }

    // One line per slot: "2: 12 -> 22 -> 42", an empty slot is "0: -".
    @Override
    public void display() {
        for (int i = 0; i < table.length; i++) {
            StringBuilder line = new StringBuilder(i + ": ");
            if (table[i] == null) {
                line.append("-");
            }
            for (Node node = table[i]; node != null; node = node.next) {
                line.append(node.key);
                if (node.next != null) {
                    line.append(" -> ");
                }
            }
            System.out.println(line);
        }
    }
}
