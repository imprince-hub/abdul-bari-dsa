package m34_hashing_techniques;

// Lectures 1 to 3.
public class HashFunctionsDemo {
    public static void main(String[] args) {
        demoDirectAddress();
        demoModulo();
        demoMidSquare();
        demoFolding();
        demoErrors();
    }

    // Lectures 1 and 2. Keys 0..20.
    // Expected:
    //   insert(8) = true
    //   insert(0) = true
    //   insert(20) = true
    //   insert(8) again = false
    //   size = 3, capacity = 21
    //   contains(20) = true, contains(5) = false
    //   delete(8) = true, delete(8) again = false
    //   contains(8) = false, size = 2
    // then an empty line
    // Only 3 keys, but 21 slots.
    private static void demoDirectAddress() {
        DirectAddressTable table = new DirectAddressTable(20);
        System.out.println("insert(8) = " + table.insert(8));
        System.out.println("insert(0) = " + table.insert(0));
        System.out.println("insert(20) = " + table.insert(20));
        System.out.println("insert(8) again = " + table.insert(8));
        System.out.println("size = " + table.size() + ", capacity = " + table.capacity());
        System.out.println("contains(20) = " + table.contains(20) + ", contains(5) = " + table.contains(5));
        System.out.println("delete(8) = " + table.delete(8) + ", delete(8) again = " + table.delete(8));
        System.out.println("contains(8) = " + table.contains(8) + ", size = " + table.size());
        System.out.println();
    }

    // Lecture 3.
    // Expected:
    //   modulo(26, 10) = 6
    //   modulo(36, 10) = 6
    //   modulo(6, 10) = 6
    //   modulo(0, 10) = 0
    //   modulo(-7, 10) = 3
    //   modulo(-10, 10) = 0
    //   modulo(2147483647, 10) = 7
    //   modulo(-2147483648, 10) = 2
    // then an empty line
    // 26, 36 and 6 all give 6: a collision.
    private static void demoModulo() {
        int[] keys = {26, 36, 6, 0, -7, -10, Integer.MAX_VALUE, Integer.MIN_VALUE};
        for (int key : keys) {
            System.out.println("modulo(" + key + ", 10) = " + HashFunctions.modulo(key, 10));
        }
        System.out.println();
    }

    // Lecture 3.
    // Expected:
    //   midSquare(0, 100) = 0
    //   midSquare(3, 100) = 9
    //   midSquare(4, 100) = 16
    //   midSquare(11, 100) = 2
    //   midSquare(35, 100) = 22
    //   midSquare(-35, 100) = 22
    //   midSquare(123456789, 100) = 7
    //   midSquare(-2147483648, 100) = 8
    //   midSquare(13, 5) = 1
    // then an empty line
    // Squares: 0, 9, 16, 121, 1225, 1225, 15241578750190521, 4611686018427387904, 169.
    // The last line has a small size, so it also checks the final mod: middle digit 6, 6 mod 5 = 1.
    private static void demoMidSquare() {
        int[] keys = {0, 3, 4, 11, 35, -35, 123456789, Integer.MIN_VALUE};
        for (int key : keys) {
            System.out.println("midSquare(" + key + ", 100) = " + HashFunctions.midSquare(key, 100));
        }
        System.out.println("midSquare(13, 5) = " + HashFunctions.midSquare(13, 5));
        System.out.println();
    }

    // Lecture 3.
    // Expected:
    //   folding(0, 100) = 0
    //   folding(7, 100) = 7
    //   folding(123347, 100) = 92
    //   folding(12345, 100) = 69
    //   folding(-12345, 100) = 69
    //   folding(-2147483648, 100) = 0
    //   folding(123347, 10) = 2
    // then an empty line
    private static void demoFolding() {
        int[] keys = {0, 7, 123347, 12345, -12345, Integer.MIN_VALUE};
        for (int key : keys) {
            System.out.println("folding(" + key + ", 100) = " + HashFunctions.folding(key, 100));
        }
        System.out.println("folding(123347, 10) = " + HashFunctions.folding(123347, 10));
        System.out.println();
    }

    // Lectures 1 to 3.
    // Expected:
    //   insert(21): IllegalArgumentException: key out of range: 21
    //   contains(-1): IllegalArgumentException: key out of range: -1
    //   delete(21): IllegalArgumentException: key out of range: 21
    //   modulo(5, 0): IllegalArgumentException: size must be positive: 0
    //   midSquare(5, -1): IllegalArgumentException: size must be positive: -1
    //   folding(5, 0): IllegalArgumentException: size must be positive: 0
    // then an empty line
    private static void demoErrors() {
        DirectAddressTable table = new DirectAddressTable(20);
        printError("insert(21)", () -> table.insert(21));
        printError("contains(-1)", () -> table.contains(-1));
        printError("delete(21)", () -> table.delete(21));
        printError("modulo(5, 0)", () -> HashFunctions.modulo(5, 0));
        printError("midSquare(5, -1)", () -> HashFunctions.midSquare(5, -1));
        printError("folding(5, 0)", () -> HashFunctions.folding(5, 0));
        System.out.println();
    }

    private static void printError(String label, Runnable action) {
        try {
            action.run();
            System.out.println(label + ": no exception");
        } catch (RuntimeException e) {
            System.out.println(label + ": " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
