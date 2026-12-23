package m33_graphs;

import java.util.Random;

// Lectures 11 and 12. Runs as soon as every method in SimpleDisjointSet, DisjointSet and GraphCycles is done.
public class DisjointSetDemo {
    private static final int[][] UNDIRECTED_EDGES = {{1, 2}, {1, 3}, {2, 4}, {3, 4}, {4, 5}, {4, 6}};
    private static final int[][] TREE_EDGES = {{1, 2}, {1, 3}, {1, 4}, {2, 5}, {2, 6}, {3, 7}};

    public static void main(String[] args) {
        demoSimple();
        demoSimpleChain();
        demoWeightedUnion();
        demoCollapsingFind();
        demoCycle();
        demoErrors();
        demoLarge();
        demoRandomCheck();
    }

    // Lecture 11. SimpleDisjointSet of 8. Expected:
    //   parent = [-1, -1, -1, -1, -1, -1, -1, -1]
    //   union(1, 2) = true
    //   union(3, 4) = true
    //   union(1, 3) = true
    //   union(5, 6) = true
    //   parent = [-1, 1, 1, 3, -1, 5, -1, -1]
    //   find(4) = 1, find(6) = 5, find(8) = 8
    //   sameSet(2, 4) = true, sameSet(2, 5) = false
    //   union(2, 4) = false
    // Sets now: {1, 2, 3, 4} {5, 6} {7} {8}. 4 -> 3 -> 1, so find(4) takes two steps.
    // union(2, 4) is false: 2 and 4 already share root 1 (as a graph edge, it would close a cycle).
    // then an empty line
    private static void demoSimple() {
        SimpleDisjointSet sets = new SimpleDisjointSet(8);
        sets.display();
        System.out.println("union(1, 2) = " + sets.union(1, 2));
        System.out.println("union(3, 4) = " + sets.union(3, 4));
        System.out.println("union(1, 3) = " + sets.union(1, 3));
        System.out.println("union(5, 6) = " + sets.union(5, 6));
        sets.display();
        System.out.println("find(4) = " + sets.find(4) + ", find(6) = " + sets.find(6) + ", find(8) = " + sets.find(8));
        System.out.println("sameSet(2, 4) = " + sets.sameSet(2, 4) + ", sameSet(2, 5) = " + sets.sameSet(2, 5));
        System.out.println("union(2, 4) = " + sets.union(2, 4));
        System.out.println();
    }

    // Lectures 11 and 12. union(2, 1), union(3, 2), ..., union(6, 5) on both versions, size 6. Expected:
    //   simple:   parent = [2, 3, 4, 5, 6, -1]
    //   weighted: parent = [2, -6, 2, 2, 2, 2]
    //   depth(1): simple = 5, weighted = 1
    // Simple union always hangs the new root under the old one, so it builds a chain 1 -> 2 -> ... -> 6.
    // Weighted union puts every single vertex under the big set's root 2, which holds -6 (6 elements).
    // then an empty line
    private static void demoSimpleChain() {
        SimpleDisjointSet simple = new SimpleDisjointSet(6);
        DisjointSet weighted = new DisjointSet(6);
        for (int v = 1; v < 6; v++) {
            simple.union(v + 1, v);
            weighted.union(v + 1, v);
        }
        System.out.print("simple:   ");
        simple.display();
        System.out.print("weighted: ");
        weighted.display();
        System.out.println("depth(1): simple = " + simple.depth(1) + ", weighted = " + weighted.depth(1));
        System.out.println();
    }

    // Lecture 12. DisjointSet of 8. Expected:
    //   union(1, 2) = true
    //   union(3, 4) = true
    //   union(5, 3) = true
    //   union(1, 5) = true
    //   parent = [3, 1, -5, 3, 3, -1, -1, -1]
    //   setSize(2) = 5, setSize(8) = 1, setCount = 4
    //   union(2, 4) = false, setCount = 4
    // union(5, 3): 5 is alone (-1), 3's set has 2 (-2), so 5 goes under 3 even though 5 was named first.
    // union(1, 5): root 1 has size 2, root 3 has size 3, so 1 goes under 3 and parent[3] becomes -5.
    // then an empty line
    private static void demoWeightedUnion() {
        DisjointSet sets = new DisjointSet(8);
        System.out.println("union(1, 2) = " + sets.union(1, 2));
        System.out.println("union(3, 4) = " + sets.union(3, 4));
        System.out.println("union(5, 3) = " + sets.union(5, 3));
        System.out.println("union(1, 5) = " + sets.union(1, 5));
        sets.display();
        System.out.println("setSize(2) = " + sets.setSize(2) + ", setSize(8) = " + sets.setSize(8)
                + ", setCount = " + sets.setCount());
        System.out.println("union(2, 4) = " + sets.union(2, 4) + ", setCount = " + sets.setCount());
        System.out.println();
    }

    // Lecture 12. DisjointSet of 4: union(1, 2), union(3, 4), union(1, 3). Expected:
    //   parent = [-4, 1, 1, 3]
    //   depth(4) = 2
    //   find(4) = 1
    //   parent = [-4, 1, 1, 1]
    //   depth(4) = 1
    // Equal sizes in union(1, 3), so 3 goes under 1 and 4 is two steps from the root.
    // find(4) collapses the path: parent[4] changes from 3 to 1.
    // then an empty line
    private static void demoCollapsingFind() {
        DisjointSet sets = new DisjointSet(4);
        sets.union(1, 2);
        sets.union(3, 4);
        sets.union(1, 3);
        sets.display();
        System.out.println("depth(4) = " + sets.depth(4));
        System.out.println("find(4) = " + sets.find(4));
        sets.display();
        System.out.println("depth(4) = " + sets.depth(4));
        System.out.println();
    }

    // Lecture 11. GraphCycles.hasCycle. Expected:
    //   6-vertex graph: hasCycle = true
    //   tree: hasCycle = false
    //   self loop (1,1): hasCycle = true
    //   parallel (1,2) (2,1): hasCycle = true
    //   no edges: hasCycle = false
    // 6-vertex graph: edge (3, 4) closes 1-2-4-3-1. The tree has 7 vertices and 6 edges, so no cycle.
    // then an empty line
    private static void demoCycle() {
        System.out.println("6-vertex graph: hasCycle = " + GraphCycles.hasCycle(6, UNDIRECTED_EDGES));
        System.out.println("tree: hasCycle = " + GraphCycles.hasCycle(7, TREE_EDGES));
        System.out.println("self loop (1,1): hasCycle = " + GraphCycles.hasCycle(2, new int[][] {{1, 1}}));
        System.out.println("parallel (1,2) (2,1): hasCycle = " + GraphCycles.hasCycle(2, new int[][] {{1, 2}, {2, 1}}));
        System.out.println("no edges: hasCycle = " + GraphCycles.hasCycle(3, new int[0][]));
        System.out.println();
    }

    // Each wrong call in its own try/catch. sets is a DisjointSet of 8. Expected:
    //   new DisjointSet(-1): IllegalArgumentException: size must not be negative: -1
    //   new SimpleDisjointSet(-1): IllegalArgumentException: size must not be negative: -1
    //   find(0): IllegalArgumentException: vertex out of range: 0
    //   find(9) on 8: IllegalArgumentException: vertex out of range: 9
    //   union(1, 9) on 8: IllegalArgumentException: vertex out of range: 9
    //   find(1) on size 0: IllegalArgumentException: vertex out of range: 1
    //   hasCycle(6, null): NullPointerException: edges must not be null
    //   hasCycle(6, {{1, 7}}): IllegalArgumentException: vertex out of range: 7
    // then an empty line
    private static void demoErrors() {
        DisjointSet sets = new DisjointSet(8);
        printError("new DisjointSet(-1)", () -> new DisjointSet(-1));
        printError("new SimpleDisjointSet(-1)", () -> new SimpleDisjointSet(-1));
        printError("find(0)", () -> sets.find(0));
        printError("find(9) on 8", () -> sets.find(9));
        printError("union(1, 9) on 8", () -> sets.union(1, 9));
        printError("find(1) on size 0", () -> new DisjointSet(0).find(1));
        printError("hasCycle(6, null)", () -> GraphCycles.hasCycle(6, null));
        printError("hasCycle(6, {{1, 7}})", () -> GraphCycles.hasCycle(6, new int[][] {{1, 7}}));
        System.out.println();
    }

    // Chain of 100000 built like demoSimpleChain: union(v + 1, v) for v = 1..99999. Expected:
    //   chain of 100000: simple depth(1) = 99999, weighted depth(1) = 1
    //   weighted: setSize(1) = 100000, setCount = 1
    // find on the simple chain from vertex 1 walks 99999 links; on the weighted one it walks 1.
    // then an empty line
    private static void demoLarge() {
        int n = 100000;
        SimpleDisjointSet simple = new SimpleDisjointSet(n);
        DisjointSet weighted = new DisjointSet(n);
        for (int v = 1; v < n; v++) {
            simple.union(v + 1, v);
            weighted.union(v + 1, v);
        }
        System.out.println("chain of " + n + ": simple depth(1) = " + simple.depth(1)
                + ", weighted depth(1) = " + weighted.depth(1));
        System.out.println("weighted: setSize(1) = " + weighted.setSize(1) + ", setCount = " + weighted.setCount());
        System.out.println();
    }

    // 300 rounds, new Random(42): n = 1 + random.nextInt(20), then random.nextInt(2 * n) random unions on both
    // versions and on a plain label array (label[v] = which set v is in, merged by relabelling).
    // union's return value, setCount, sameSet for every pair and setSize for every vertex must match the labels.
    // Expected:
    //   random check: 300 rounds, 0 failures
    // Helper: private static int roundFailures(Random random), returns the mismatches of one round.
    private static void demoRandomCheck() {
        Random random = new Random(42);
        int rounds = 300;
        int failures = 0;
        for (int round = 0; round < rounds; round++) {
            failures += roundFailures(random);
        }
        System.out.println("random check: " + rounds + " rounds, " + failures + " failures");
    }

    // Runs action and prints "label: ExceptionName: message". Prints "label: no exception" if nothing is thrown.
    private static void printError(String label, Runnable action) {
        try {
            action.run();
            System.out.println(label + ": no exception");
        } catch (RuntimeException e) {
            System.out.println(label + ": " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    // One round: random unions on SimpleDisjointSet, DisjointSet and a label array, then compare everything.
    private static int roundFailures(Random random) {
        int n = 1 + random.nextInt(20);
        SimpleDisjointSet simple = new SimpleDisjointSet(n);
        DisjointSet weighted = new DisjointSet(n);
        int[] label = new int[n + 1];
        for (int v = 1; v <= n; v++) {
            label[v] = v;
        }
        int sets = n;
        int failures = 0;
        int unions = random.nextInt(2 * n);
        for (int i = 0; i < unions; i++) {
            int u = 1 + random.nextInt(n);
            int v = 1 + random.nextInt(n);
            boolean merged = label[u] != label[v];
            if (merged) {
                int old = label[v];
                for (int w = 1; w <= n; w++) {
                    if (label[w] == old) {
                        label[w] = label[u];
                    }
                }
                sets--;
            }
            if (simple.union(u, v) != merged) {
                failures++;
            }
            if (weighted.union(u, v) != merged) {
                failures++;
            }
        }
        if (weighted.setCount() != sets) {
            failures++;
        }
        for (int u = 1; u <= n; u++) {
            int size = 0;
            for (int v = 1; v <= n; v++) {
                boolean same = label[u] == label[v];
                if (same) {
                    size++;
                }
                if (simple.sameSet(u, v) != same || weighted.sameSet(u, v) != same) {
                    failures++;
                }
            }
            if (weighted.setSize(u) != size) {
                failures++;
            }
        }
        return failures;
    }
}
