package m33_graphs;

import java.util.Arrays;
import java.util.Random;

public class BfsDemo {
    private static final int[][] UNDIRECTED_EDGES = {{1, 2}, {1, 3}, {2, 4}, {3, 4}, {4, 5}, {4, 6}};
    private static final int[][] DIRECTED_EDGES = {{1, 2}, {2, 3}, {3, 1}, {3, 4}};

    public static void main(String[] args) {
        demoBfsMatrix();
        demoBfsEdgeOrder();
        demoBfsDirected();
        demoBfsNotConnected();
        demoBfsErrors();
        demoBfsLarge();
        demoBfsRandomCheck();
    }

    // Lectures 7 and 8. Undirected graph, 6 vertices, edges (1,2) (1,3) (2,4) (3,4) (4,5) (4,6),
    // built as an AdjacencyMatrixGraph and as an AdjacencyListGraph (same edge order). Expected:
    //   matrix bfs(1) = [1, 2, 3, 4, 5, 6]
    //   matrix bfs(4) = [4, 2, 3, 5, 6, 1]
    //   list bfs(1) = [1, 2, 3, 4, 5, 6]
    // bfs(4): level 0 is 4, level 1 is its neighbours 2 3 5 6, level 2 is 1 (reached from 2).
    // then an empty line
    private static void demoBfsMatrix() {
        AdjacencyMatrixGraph matrix = matrixOf(6, false, UNDIRECTED_EDGES);
        AdjacencyListGraph list = listOf(6, false, UNDIRECTED_EDGES);
        System.out.println("matrix bfs(1) = " + Arrays.toString(GraphSearch.bfs(matrix, 1)));
        System.out.println("matrix bfs(4) = " + Arrays.toString(GraphSearch.bfs(matrix, 4)));
        System.out.println("list bfs(1) = " + Arrays.toString(GraphSearch.bfs(list, 1)));
        System.out.println();
    }

    // Lecture 7: "BFS order is not unique". Same graph as an AdjacencyListGraph, but the edges added in
    // REVERSE order: (4,6) (4,5) (3,4) (2,4) (1,3) (1,2). display(), then bfs. Expected:
    //   1: 3 2
    //   2: 4 1
    //   3: 4 1
    //   4: 6 5 3 2
    //   5: 4
    //   6: 4
    //   bfs(1) = [1, 3, 2, 4, 6, 5]
    //   bfs(4) = [4, 6, 5, 3, 2, 1]
    // Different order from demoBfsMatrix, but still level by level, so still a valid BFS.
    // then an empty line
    private static void demoBfsEdgeOrder() {
        AdjacencyListGraph list = new AdjacencyListGraph(6, false);
        for (int i = UNDIRECTED_EDGES.length - 1; i >= 0; i--) {
            list.addEdge(UNDIRECTED_EDGES[i][0], UNDIRECTED_EDGES[i][1]);
        }
        list.display();
        System.out.println("bfs(1) = " + Arrays.toString(GraphSearch.bfs(list, 1)));
        System.out.println("bfs(4) = " + Arrays.toString(GraphSearch.bfs(list, 4)));
        System.out.println();
    }

    // Directed, 4 vertices, edges 1->2 2->3 3->1 3->4, as a matrix and as a list. Expected:
    //   directed bfs(1) = [1, 2, 3, 4] (list: [1, 2, 3, 4])
    //   directed bfs(2) = [2, 3, 1, 4]
    //   directed bfs(4) = [4]
    // 4 has no out-edges, so from 4 nothing else is reachable.
    // then an empty line
    private static void demoBfsDirected() {
        AdjacencyMatrixGraph matrix = matrixOf(4, true, DIRECTED_EDGES);
        AdjacencyListGraph list = listOf(4, true, DIRECTED_EDGES);
        System.out.println("directed bfs(1) = " + Arrays.toString(GraphSearch.bfs(matrix, 1))
                + " (list: " + Arrays.toString(GraphSearch.bfs(list, 1)) + ")");
        System.out.println("directed bfs(2) = " + Arrays.toString(GraphSearch.bfs(matrix, 2)));
        System.out.println("directed bfs(4) = " + Arrays.toString(GraphSearch.bfs(matrix, 4)));
        System.out.println();
    }

    // The 6-vertex undirected graph again, but new AdjacencyMatrixGraph(7, false): vertex 7 has no edges.
    // Then a graph with one vertex. Expected:
    //   7 vertices: bfs(1) = [1, 2, 3, 4, 5, 6], bfs(7) = [7]
    //   one vertex: bfs(1) = [1]
    // then an empty line
    private static void demoBfsNotConnected() {
        AdjacencyMatrixGraph graph = matrixOf(7, false, UNDIRECTED_EDGES);
        System.out.println("7 vertices: bfs(1) = " + Arrays.toString(GraphSearch.bfs(graph, 1))
                + ", bfs(7) = " + Arrays.toString(GraphSearch.bfs(graph, 7)));
        AdjacencyMatrixGraph one = new AdjacencyMatrixGraph(1, false);
        System.out.println("one vertex: bfs(1) = " + Arrays.toString(GraphSearch.bfs(one, 1)));
        System.out.println();
    }

    // Each wrong call in its own try/catch. g is the 6-vertex matrix. Expected:
    //   bfs(null, 1): NullPointerException: graph must not be null
    //   bfs(g, 0): IllegalArgumentException: vertex out of range: 0
    //   bfs(g, 7) on 6 vertices: IllegalArgumentException: vertex out of range: 7
    //   bfs on 0 vertices, start 1: IllegalArgumentException: vertex out of range: 1
    // then an empty line
    private static void demoBfsErrors() {
        AdjacencyMatrixGraph g = matrixOf(6, false, UNDIRECTED_EDGES);
        printError("bfs(null, 1)", () -> GraphSearch.bfs(null, 1));
        printError("bfs(g, 0)", () -> GraphSearch.bfs(g, 0));
        printError("bfs(g, 7) on 6 vertices", () -> GraphSearch.bfs(g, 7));
        printError("bfs on 0 vertices, start 1", () -> GraphSearch.bfs(new AdjacencyMatrixGraph(0, false), 1));
        System.out.println();
    }

    // AdjacencyListGraph only (a matrix of 100000 vertices would need 10^10 ints, about 40 GB).
    // Path 1-2-3-...-100000, then a star (1 joined to every other vertex). Expected:
    //   path of 100000: visited = 100000, first = 1, last = 100000
    //   path from 50000: first 5 = [50000, 49999, 50001, 49998, 50002], last = 100000
    //   star from 100000: first 3 = [100000, 1, 2], visited = 100000
    // From the middle, BFS goes out one step left, one step right, like rings in water.
    // In the star, 100000's only neighbour is 1, and 1's neighbours were added as 2, 3, ... 100000.
    // then an empty line
    private static void demoBfsLarge() {
        int n = 100000;
        AdjacencyListGraph path = new AdjacencyListGraph(n, false);
        for (int v = 1; v < n; v++) {
            path.addEdge(v, v + 1);
        }
        int[] order = GraphSearch.bfs(path, 1);
        System.out.println("path of " + n + ": visited = " + order.length + ", first = " + order[0]
                + ", last = " + order[order.length - 1]);
        int[] fromMiddle = GraphSearch.bfs(path, n / 2);
        System.out.println("path from " + n / 2 + ": first 5 = " + Arrays.toString(Arrays.copyOf(fromMiddle, 5))
                + ", last = " + fromMiddle[fromMiddle.length - 1]);
        AdjacencyListGraph star = new AdjacencyListGraph(n, false);
        for (int v = 2; v <= n; v++) {
            star.addEdge(1, v);
        }
        int[] fromLeaf = GraphSearch.bfs(star, n);
        System.out.println("star from " + n + ": first 3 = " + Arrays.toString(Arrays.copyOf(fromLeaf, 3))
                + ", visited = " + fromLeaf.length);
        System.out.println();
    }

    // 500 random graphs, new Random(41): n = 1 + random.nextInt(12), directed = random.nextBoolean().
    // Build a matrix and a list with the same edges, adding each pair with random.nextInt(3) == 0, in the
    // order u = 1..n, v = 1..n (directed) or v = u + 1..n (undirected), skipping u == v.
    // That order makes every list come out sorted, so for every start s, bfs on the matrix must equal
    // bfs on the list, and the sorted list neighbours must equal the matrix neighbours. Count mismatches. Expected:
    //   random check: 500 graphs, 0 failures
    // Helper: private static int roundFailures(Random random), returns the mismatches of one graph.
    private static void demoBfsRandomCheck() {
        Random random = new Random(41);
        int graphs = 500;
        int failures = 0;
        for (int round = 0; round < graphs; round++) {
            failures += roundFailures(random);
        }
        System.out.println("random check: " + graphs + " graphs, " + failures + " failures");
    }

    private static AdjacencyMatrixGraph matrixOf(int vertexCount, boolean directed, int[][] edges) {
        AdjacencyMatrixGraph graph = new AdjacencyMatrixGraph(vertexCount, directed);
        for (int[] edge : edges) {
            graph.addEdge(edge[0], edge[1]);
        }
        return graph;
    }

    private static AdjacencyListGraph listOf(int vertexCount, boolean directed, int[][] edges) {
        AdjacencyListGraph graph = new AdjacencyListGraph(vertexCount, directed);
        for (int[] edge : edges) {
            graph.addEdge(edge[0], edge[1]);
        }
        return graph;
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

    // One random graph built as a matrix and as a list with the same edges, in sorted order so every list is sorted.
    // Counts starts where the two BFS orders differ, plus vertices whose sorted list neighbours differ from the matrix's.
    private static int roundFailures(Random random) {
        int n = 1 + random.nextInt(12);
        boolean directed = random.nextBoolean();
        AdjacencyMatrixGraph matrix = new AdjacencyMatrixGraph(n, directed);
        AdjacencyListGraph list = new AdjacencyListGraph(n, directed);
        for (int u = 1; u <= n; u++) {
            int firstV = directed ? 1 : u + 1;
            for (int v = firstV; v <= n; v++) {
                if (u != v && random.nextInt(3) == 0) {
                    matrix.addEdge(u, v);
                    list.addEdge(u, v);
                }
            }
        }
        int failures = 0;
        for (int s = 1; s <= n; s++) {
            if (!Arrays.equals(GraphSearch.bfs(matrix, s), GraphSearch.bfs(list, s))) {
                failures++;
            }
            int[] listNeighbors = list.neighbors(s);
            Arrays.sort(listNeighbors);
            if (!Arrays.equals(listNeighbors, matrix.neighbors(s))) {
                failures++;
            }
        }
        return failures;
    }
}
