package m33_graphs;

import java.util.Arrays;

// Lecture 11 (Disjoint Subsets). Elements 1..size, each starts in its own set.
// One array, like the lecture: parent[v] > 0 means "v's parent is parent[v]", parent[v] = -1 means "v is a root".
// Index 0 is unused. This is the plain version: find walks up, union just hangs one root under the other.
// DisjointSet.java is the lecture 12 version (weighted union, collapsing find).
public class SimpleDisjointSet {
    private final int[] parent;

    // Every element starts as a root: parent[1..size] = -1.
    public SimpleDisjointSet(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("size must not be negative: " + size);
        }
        parent = new int[size + 1];
        Arrays.fill(parent, 1, size + 1, -1);
    }

    public int size() {
        return parent.length - 1;
    }

    // The root of v's set. Walk up while parent[v] is positive. Does not change the array.
    // v outside 1..size throws IllegalArgumentException("vertex out of range: " + v).
    public int find(int v) {
        checkVertex(v);
        while (parent[v] > 0) {
            v = parent[v];
        }
        return v;
    }

    // Joins the sets of u and v: find both roots, then parent[rootV] = rootU.
    // Returns false and changes nothing if u and v are already in the same set (for a graph edge: a cycle).
    // Variables: int rootU, int rootV.
    public boolean union(int u, int v) {
        int rootU = find(u);
        int rootV = find(v);
        if (rootU == rootV) {
            return false;
        }
        parent[rootV] = rootU;
        return true;
    }

    // true if u and v have the same root.
    public boolean sameSet(int u, int v) {
        return find(u) == find(v);
    }

    // Number of parent links from v up to its root (a root has depth 0). Does not change the array.
    // Shows why lecture 12 is needed: in the demo a chain of 100000 gets depth 99999 here.
    // Variable: int steps.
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
