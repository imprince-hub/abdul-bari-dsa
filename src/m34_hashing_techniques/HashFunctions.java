package m34_hashing_techniques;

// Lecture 3 (Hash Functions). A hash function turns a key into an index 0..size-1 of the hash table.
// Good hash function: easy to compute and spreads the keys evenly over the table.
// All three methods throw IllegalArgumentException("size must be positive: " + size) when size < 1.
public final class HashFunctions {
    private HashFunctions() {
    }

    // h(key) = key mod size. The result must be 0..size-1 for negative keys too: modulo(-7, 10) = 3.
    // Careful: Java's % gives -7 % 10 = -7, which is not a valid index.
    // The hash tables in this folder all use this function.
    public static int modulo(int key, int size) {
        checkSize(size);
        int remainder = key % size;
        if (remainder < 0) {
            return remainder + size;
        }
        return remainder;
    }

    // Square the key, take the middle digit of the square, then mod size.
    // 11 * 11 = 121, middle digit 2. If the square has an even number of digits, take the middle two:
    // 35 * 35 = 1225, middle two 22. A one-digit square is its own middle.
    // Careful: the square of a big int does not fit in an int.
    // Variables: long square, String digits, int mid.
    public static int midSquare(int key, int size) {
        throw new UnsupportedOperationException("TODO: lecture 3");
    }

    // Cut the key into parts of two digits starting from the right, add the parts, then mod size.
    // 123347 -> 12 + 33 + 47 = 92. 12345 -> 1 + 23 + 45 = 69. The sign is ignored: -12345 also gives 69.
    // Careful: Math.abs(Integer.MIN_VALUE) is still negative as an int.
    // Variables: long rest, int sum.
    public static int folding(int key, int size) {
        throw new UnsupportedOperationException("TODO: lecture 3");
    }

    // size < 1 throws IllegalArgumentException("size must be positive: " + size).
    private static void checkSize(int size) {
        if (size < 1) {
            throw new IllegalArgumentException("size must be positive: " + size);
        }
    }
}
