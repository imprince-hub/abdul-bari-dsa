package m33_graphs;

import java.util.Arrays;
import java.util.Random;

public class DfsDemo {
    private static final int[][] UNDIRECTED_EDGES = {{1, 2}, {1, 3}, {2, 4}, {3, 4}, {4, 5}, {4, 6}};
    private static final int[][] DIRECTED_EDGES = {{1, 2}, {2, 3}, {3, 1}, {3, 4}};
    private static final int[][] TREE_EDGES = {{1, 2}, {1, 3}, {1, 4}, {2, 5}, {2, 6}, {3, 7}};

    public static void main(String[] args) {
        demoDfsMatrix();
        demoDfsTree();
        demoDfsEdgeOrder();
        demoDfsDirected();
        demoDfsNotConnected();
        demoDfsErrors();
        demoDfsLarge();
        demoDfsRandomCheck();
    }

    // Lectures 9 and 10. The 6-vertex undirected AdjacencyMatrixGraph from BfsDemo:
    // edges (1,2) (1,3) (2,4) (3,4) (4,5) (4,6). Expected:
    //   dfsRecursive(1) = [1, 2, 4, 3, 5, 6]
    //   dfsRecursive(4) = [4, 2, 1, 3, 5, 6]
    //   dfs(1) = [1, 2, 4, 3, 5, 6]
    //   bfs(1) = [1, 2, 3, 4, 5, 6]
    // dfs(1): from 1 go to 2, from 2 straight on to 4, from 4 to 3 (1 is done), back to 4, then 5, back, 6.
    // bfs(1) finishes 2 and 3 (level 1) before it reaches 4.
    // then an empty line
    private static void demoDfsMatrix() {
        AdjacencyMatrixGraph matrix = matrixOf(6, false, UNDIRECTED_EDGES);
        System.out.println("dfsRecursive(1) = " + Arrays.toString(GraphSearch.dfsRecursive(matrix, 1)));
        System.out.println("dfsRecursive(4) = " + Arrays.toString(GraphSearch.dfsRecursive(matrix, 4)));
        System.out.println("dfs(1) = " + Arrays.toString(GraphSearch.dfs(matrix, 1)));
        System.out.println("bfs(1) = " + Arrays.toString(GraphSearch.bfs(matrix, 1)));
        System.out.println();
    }

    // A tree (undirected matrix, 7 vertices): (1,2) (1,3) (1,4) (2,5) (2,6) (3,7). Expected:
    //   tree dfs(1) = [1, 2, 5, 6, 3, 7, 4]
    //   tree bfs(1) = [1, 2, 3, 4, 5, 6, 7]
    // On a tree, DFS is preorder and BFS is level order (m27/m28).
    // then an empty line
    private static void demoDfsTree() {
        AdjacencyMatrixGraph tree = matrixOf(7, false, TREE_EDGES);
        System.out.println("tree dfs(1) = " + Arrays.toString(GraphSearch.dfs(tree, 1)));
        System.out.println("tree bfs(1) = " + Arrays.toString(GraphSearch.bfs(tree, 1)));
        System.out.println();
    }

    // The 6-vertex graph as an AdjacencyListGraph with the edges added in REVERSE order, like
    // BfsDemo.demoBfsEdgeOrder. Expected:
    //   dfs(1) = [1, 3, 4, 6, 5, 2]
    //   dfs(4) = [4, 6, 5, 3, 1, 2]
    // Different order, still a valid DFS: neighbour order decides which branch goes first.
    // then an empty line
    private static void demoDfsEdgeOrder() {
        AdjacencyListGraph list = new AdjacencyListGraph(6, false);
        for (int i = UNDIRECTED_EDGES.length - 1; i >= 0; i--) {
            list.addEdge(UNDIRECTED_EDGES[i][0], UNDIRECTED_EDGES[i][1]);
        }
        System.out.println("dfs(1) = " + Arrays.toString(GraphSearch.dfs(list, 1)));
        System.out.println("dfs(4) = " + Arrays.toString(GraphSearch.dfs(list, 4)));
        System.out.println();
    }

    // Directed matrix, 4 vertices: 1->2 2->3 3->1 3->4. Expected:
    //   directed dfs(1) = [1, 2, 3, 4]
    //   directed dfs(3) = [3, 1, 2, 4]
    //   directed dfs(4) = [4]
    // then an empty line
    private static void demoDfsDirected() {
        AdjacencyMatrixGraph matrix = matrixOf(4, true, DIRECTED_EDGES);
        System.out.println("directed dfs(1) = " + Arrays.toString(GraphSearch.dfs(matrix, 1)));
        System.out.println("directed dfs(3) = " + Arrays.toString(GraphSearch.dfs(matrix, 3)));
        System.out.println("directed dfs(4) = " + Arrays.toString(GraphSearch.dfs(matrix, 4)));
        System.out.println();
    }

    // The 6-vertex graph in new AdjacencyMatrixGraph(7, false) (7 has no edges), then one vertex. Expected:
    //   7 vertices: dfs(1) = [1, 2, 4, 3, 5, 6], dfs(7) = [7]
    //   one vertex: dfs(1) = [1]
    // then an empty line
    private static void demoDfsNotConnected() {
        AdjacencyMatrixGraph graph = matrixOf(7, false, UNDIRECTED_EDGES);
        System.out.println("7 vertices: dfs(1) = " + Arrays.toString(GraphSearch.dfs(graph, 1))
                + ", dfs(7) = " + Arrays.toString(GraphSearch.dfs(graph, 7)));
        AdjacencyMatrixGraph one = new AdjacencyMatrixGraph(1, false);
        System.out.println("one vertex: dfs(1) = " + Arrays.toString(GraphSearch.dfs(one, 1)));
        System.out.println();
    }

    // Each wrong call in its own try/catch, for dfs and for dfsRecursive. g is the 6-vertex matrix. Expected:
    //   dfs(null, 1): NullPointerException: graph must not be null
    //   dfs(g, 0): IllegalArgumentException: vertex out of range: 0
    //   dfs(g, 7) on 6 vertices: IllegalArgumentException: vertex out of range: 7
    //   dfs on 0 vertices, start 1: IllegalArgumentException: vertex out of range: 1
    //   dfsRecursive(null, 1): NullPointerException: graph must not be null
    //   dfsRecursive(g, 0): IllegalArgumentException: vertex out of range: 0
    // then an empty line
    private static void demoDfsErrors() {
        AdjacencyMatrixGraph g = matrixOf(6, false, UNDIRECTED_EDGES);
        printError("dfs(null, 1)", () -> GraphSearch.dfs(null, 1));
        printError("dfs(g, 0)", () -> GraphSearch.dfs(g, 0));
        printError("dfs(g, 7) on 6 vertices", () -> GraphSearch.dfs(g, 7));
        printError("dfs on 0 vertices, start 1", () -> GraphSearch.dfs(new AdjacencyMatrixGraph(0, false), 1));
        printError("dfsRecursive(null, 1)", () -> GraphSearch.dfsRecursive(null, 1));
        printError("dfsRecursive(g, 0)", () -> GraphSearch.dfsRecursive(g, 0));
        System.out.println();
    }

    // AdjacencyListGraph path 1-2-...-n. Expected:
    //   dfsRecursive on path of 1000: visited = 1000, last = 1000
    //   dfs on path of 100000: visited = 100000, last = 100000
    //   dfs from 50000: first 5 = [50000, 49999, 49998, 49997, 49996], order[50000] = 50001
    //   dfsRecursive on path of 100000: StackOverflowError
    // From the middle, DFS goes all the way left to 1 first, then comes back and goes right (BfsDemo's
    // demoBfsLarge went one step each way). The last line catches StackOverflowError (an Error, not an
    // Exception) only to show the limit of recursion; never catch it in real code.
    // then an empty line
    private static void demoDfsLarge() {
        AdjacencyListGraph small = pathOf(1000);
        int[] recursiveOrder = GraphSearch.dfsRecursive(small, 1);
        System.out.println("dfsRecursive on path of 1000: visited = " + recursiveOrder.length
                + ", last = " + recursiveOrder[recursiveOrder.length - 1]);
        int n = 100000;
        AdjacencyListGraph path = pathOf(n);
        int[] order = GraphSearch.dfs(path, 1);
        System.out.println("dfs on path of " + n + ": visited = " + order.length
                + ", last = " + order[order.length - 1]);
        int[] fromMiddle = GraphSearch.dfs(path, n / 2);
        System.out.println("dfs from " + n / 2 + ": first 5 = " + Arrays.toString(Arrays.copyOf(fromMiddle, 5))
                + ", order[" + n / 2 + "] = " + fromMiddle[n / 2]);
        try {
            GraphSearch.dfsRecursive(path, 1);
            System.out.println("dfsRecursive on path of " + n + ": no error");
        } catch (StackOverflowError e) {
            System.out.println("dfsRecursive on path of " + n + ": StackOverflowError");
        }
        System.out.println();
    }

    // 500 random matrix graphs, new Random(42), built like BfsDemo.demoBfsRandomCheck. For every start s,
    // dfs and dfsRecursive must give the same array. Expected:
    //   random check: 500 graphs, 0 failures
    // Helper: private static int roundFailures(Random random), returns the mismatches of one graph.
    private static void demoDfsRandomCheck() {
        Random random = new Random(42);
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

    // Undirected path 1-2-...-n as an AdjacencyListGraph.
    private static AdjacencyListGraph pathOf(int n) {
        AdjacencyListGraph path = new AdjacencyListGraph(n, false);
        for (int v = 1; v < n; v++) {
            path.addEdge(v, v + 1);
        }
        return path;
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

    // One random matrix graph. Counts the starts where dfs and dfsRecursive give different orders.
    private static int roundFailures(Random random) {
        int n = 1 + random.nextInt(12);
        boolean directed = random.nextBoolean();
        AdjacencyMatrixGraph matrix = new AdjacencyMatrixGraph(n, directed);
        for (int u = 1; u <= n; u++) {
            int firstV = directed ? 1 : u + 1;
            for (int v = firstV; v <= n; v++) {
                if (u != v && random.nextInt(3) == 0) {
                    matrix.addEdge(u, v);
                }
            }
        }
        int failures = 0;
        for (int s = 1; s <= n; s++) {
            if (!Arrays.equals(GraphSearch.dfs(matrix, s), GraphSearch.dfsRecursive(matrix, s))) {
                failures++;
            }
        }
        return failures;
    }
}
