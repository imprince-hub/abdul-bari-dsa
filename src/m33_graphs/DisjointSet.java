package m33_graphs;

import java.util.Arrays;

// Lecture 12 (Disjoint Subsets - Improvements). Same array idea as SimpleDisjointSet, but a root stores
// minus the size of its set: parent[root] = -3 means "root of a set with 3 elements".
//   union is weighted: the root of the smaller set goes under the root of the bigger set
//   (equal sizes: rootV goes under rootU), so the trees stay short.
//   find is collapsing: after finding the root, every vertex on the way is pointed straight at the root.
// Index 0 is unused.
public class DisjointSet {
    private final int[] parent;
    private int setCount;

    // Every element starts as a root of size 1: parent[1..size] = -1, setCount = size.
    public DisjointSet(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("size must not be negative: " + size);
        }
        parent = new int[size + 1];
        Arrays.fill(parent, 1, size + 1, -1);
        setCount = size;
    }

    public int size() {
        return parent.length - 1;
    }

    // Number of separate sets right now.
    public int setCount() {
        return setCount;
    }

    // Collapsing find. Two passes:
    //   1. walk up from v to the root (variable: int root)
    //   2. walk up from v again and set parent of each vertex on the way to root (variable: int next,
    //      saved before you overwrite parent[v])
    // v outside 1..size throws IllegalArgumentException("vertex out of range: " + v).
    public int find(int v) {
        checkVertex(v);
        int root = v;
        while (parent[root] > 0) {
            root = parent[root];
        }
        while (v != root) {
            int next = parent[v];
            parent[v] = root;
            v = next;
        }
        return root;
    }

    // Weighted union. Find both roots; same root returns false and changes nothing.
    // Otherwise the bigger set's root stays the root. Careful: sizes are negative, so "bigger set" means the
    // MORE negative parent value. Add the two sizes into the new root, point the other root at it, setCount--.
    // Equal sizes: rootV goes under rootU. Returns true.
    // Variables: int rootU, int rootV.
    public boolean union(int u, int v) {
        int rootU = find(u);
        int rootV = find(v);
        if (rootU == rootV) {
            return false;
        }
        if (Math.abs(parent[rootU]) >= Math.abs(parent[rootV])) {
            parent[rootU] += parent[rootV];
            parent[rootV] = rootU;
        } else {
            parent[rootV] += parent[rootU];
            parent[rootU] = rootV;
        }
        setCount--;
        return true;
    }

    // true if u and v have the same root.
    public boolean sameSet(int u, int v) {
        return find(u) == find(v);
    }

    // Number of elements in v's set, read from the root (remember it is stored negative).
    public int setSize(int v) {
        return -parent[find(v)];
    }

    // Number of parent links from v up to its root, without collapsing (it must not change the array,
    // so the demo can show depth before and after find). Same as SimpleDisjointSet.depth.
    public int depth(int v) {
        checkVertex(v);
        int steps = 0;
        while (parent[v] > 0) {
            v = parent[v];
            steps++;
        }
        return steps;
    }

    // Prints "parent = [p1, p2, ..., pn]" (index 0 left out).
    public void display() {
        System.out.println("parent = " + Arrays.toString(Arrays.copyOfRange(parent, 1, parent.length)));
    }

    // v outside 1..size throws IllegalArgumentException("vertex out of range: " + v).
    private void checkVertex(int v) {
        if (v < 1 || v > size()) {
            throw new IllegalArgumentException("vertex out of range: " + v);
        }
    }
}
