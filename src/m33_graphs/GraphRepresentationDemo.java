package m33_graphs;

import java.util.Arrays;

public class GraphRepresentationDemo {
    private static final int[][] UNDIRECTED_EDGES = {{1, 2}, {1, 3}, {2, 4}, {3, 4}, {4, 5}, {4, 6}};
    private static final int[][] DIRECTED_EDGES = {{1, 2}, {2, 3}, {3, 1}, {3, 4}};

    public static void main(String[] args) {
        demoMatrix();
        demoList();
        demoDirected();
        demoErrors();
        demoEmpty();
    }

    // Lecture 5. Undirected AdjacencyMatrixGraph, 6 vertices, edges added in this order:
    // (1,2) (1,3) (2,4) (3,4) (4,5) (4,6). Print "adjacency matrix:", display(), then the rest. Expected:
    //   adjacency matrix:
    //   0 1 1 0 0 0
    //   1 0 0 1 0 0
    //   1 0 0 1 0 0
    //   0 1 1 0 1 1
    //   0 0 0 1 0 0
    //   0 0 0 1 0 0
    //   degree(1) = 2
    //   degree(2) = 2
    //   degree(3) = 2
    //   degree(4) = 4
    //   degree(5) = 1
    //   degree(6) = 1
    //   edges = 6, hasEdge(2, 1) = true, hasEdge(1, 4) = false
    //   neighbors(4) = [2, 3, 5, 6]
    // The matrix is symmetric (undirected). hasEdge(2, 1) is true though only addEdge(1, 2) was called.
    // then an empty line
    private static void demoMatrix() {
        AdjacencyMatrixGraph graph = matrixOf(6, false, UNDIRECTED_EDGES);
        System.out.println("adjacency matrix:");
        graph.display();
        for (int v = 1; v <= graph.vertexCount(); v++) {
            System.out.println("degree(" + v + ") = " + graph.degree(v));
        }
        System.out.println("edges = " + graph.edgeCount() + ", hasEdge(2, 1) = " + graph.hasEdge(2, 1)
                + ", hasEdge(1, 4) = " + graph.hasEdge(1, 4));
        System.out.println("neighbors(4) = " + Arrays.toString(graph.neighbors(4)));
        System.out.println();
    }

    // Lecture 5. Same graph, same edge order, as an AdjacencyListGraph. Print "adjacency list:", display(),
    // the degrees, then "compact list: " + Arrays.toString(toCompactList()). Expected:
    //   adjacency list:
    //   1: 2 3
    //   2: 1 4
    //   3: 1 4
    //   4: 2 3 5 6
    //   5: 4
    //   6: 4
    //   degree(1) = 2
    //   degree(2) = 2
    //   degree(3) = 2
    //   degree(4) = 4
    //   degree(5) = 1
    //   degree(6) = 1
    //   compact list: [0, 8, 10, 12, 14, 18, 19, 20, 2, 3, 1, 4, 1, 4, 2, 3, 5, 6, 4, 4]
    // Compact length 20 = n + 2 + 2e = 6 + 2 + 12. Vertex 4's neighbours are at index 14..17 (compact[5] = 18).
    // then an empty line
    private static void demoList() {
        AdjacencyListGraph graph = listOf(6, false, UNDIRECTED_EDGES);
        System.out.println("adjacency list:");
        graph.display();
        for (int v = 1; v <= graph.vertexCount(); v++) {
            System.out.println("degree(" + v + ") = " + graph.degree(v));
        }
        System.out.println("compact list: " + Arrays.toString(graph.toCompactList()));
        System.out.println();
    }

    // Lecture 6. Directed, 4 vertices, edges 1->2 2->3 3->1 3->4, built as BOTH a matrix and a list.
    // Print "matrix:", matrix display(), "list:", list display(), then one line per vertex with the matrix's
    // in/out and the list's in/out, then the compact list and two hasEdge calls. Expected:
    //   matrix:
    //   0 1 0 0
    //   0 0 1 0
    //   1 0 0 1
    //   0 0 0 0
    //   list:
    //   1: 2
    //   2: 3
    //   3: 1 4
    //   4:
    //   1: in = 1, out = 1 (list: in = 1, out = 1)
    //   2: in = 1, out = 1 (list: in = 1, out = 1)
    //   3: in = 1, out = 2 (list: in = 1, out = 2)
    //   4: in = 1, out = 0 (list: in = 1, out = 0)
    //   compact list: [0, 6, 7, 8, 10, 10, 2, 3, 1, 4]
    //   hasEdge(1, 2) = true, hasEdge(2, 1) = false
    // The matrix is not symmetric. Compact length 10 = n + 2 + e: a digraph stores each edge once.
    // compact[4] = compact[5] = 10, so vertex 4 has no neighbours.
    // then an empty line
    private static void demoDirected() {
        AdjacencyMatrixGraph matrix = matrixOf(4, true, DIRECTED_EDGES);
        AdjacencyListGraph list = listOf(4, true, DIRECTED_EDGES);
        System.out.println("matrix:");
        matrix.display();
        System.out.println("list:");
        list.display();
        for (int v = 1; v <= matrix.vertexCount(); v++) {
            System.out.println(v + ": in = " + matrix.inDegree(v) + ", out = " + matrix.outDegree(v)
                    + " (list: in = " + list.inDegree(v) + ", out = " + list.outDegree(v) + ")");
        }
        System.out.println("compact list: " + Arrays.toString(list.toCompactList()));
        System.out.println("hasEdge(1, 2) = " + matrix.hasEdge(1, 2) + ", hasEdge(2, 1) = " + matrix.hasEdge(2, 1));
        System.out.println();
    }

    // Each wrong call in its own try/catch, printing label, class name and message. Use the undirected
    // matrix and list from demoMatrix/demoList (build them again here) and the directed matrix. Expected:
    //   new AdjacencyMatrixGraph(-1, false): IllegalArgumentException: vertexCount must not be negative
    //   matrix addEdge(3, 3): IllegalArgumentException: self loop not allowed: 3
    //   matrix addEdge(2, 1): IllegalArgumentException: edge already exists: 2, 1
    //   matrix addEdge(1, 7): IllegalArgumentException: vertex out of range: 7
    //   list addEdge(3, 3): IllegalArgumentException: self loop not allowed: 3
    //   list addEdge(2, 1): IllegalArgumentException: edge already exists: 2, 1
    //   list neighbors(0): IllegalArgumentException: vertex out of range: 0
    //   matrix degree(1) on directed: IllegalStateException: degree is for undirected graphs, use inDegree/outDegree
    //   list inDegree(1) on undirected: IllegalStateException: inDegree is for directed graphs, use degree
    //   edges after errors: matrix = 6, list = 6
    // The last line proves a failed addEdge changes nothing.
    // then an empty line
    private static void demoErrors() {
        AdjacencyMatrixGraph matrix = matrixOf(6, false, UNDIRECTED_EDGES);
        AdjacencyListGraph list = listOf(6, false, UNDIRECTED_EDGES);
        AdjacencyMatrixGraph directed = matrixOf(4, true, DIRECTED_EDGES);
        printError("new AdjacencyMatrixGraph(-1, false)", () -> new AdjacencyMatrixGraph(-1, false));
        printError("matrix addEdge(3, 3)", () -> matrix.addEdge(3, 3));
        printError("matrix addEdge(2, 1)", () -> matrix.addEdge(2, 1));
        printError("matrix addEdge(1, 7)", () -> matrix.addEdge(1, 7));
        printError("list addEdge(3, 3)", () -> list.addEdge(3, 3));
        printError("list addEdge(2, 1)", () -> list.addEdge(2, 1));
        printError("list neighbors(0)", () -> list.neighbors(0));
        printError("matrix degree(1) on directed", () -> directed.degree(1));
        printError("list inDegree(1) on undirected", () -> list.inDegree(1));
        System.out.println("edges after errors: matrix = " + matrix.edgeCount() + ", list = " + list.edgeCount());
        System.out.println();
    }

    // 0 vertices for both, then a 3-vertex directed list with no edges, then the compact example from
    // the toCompactList comment. Expected:
    //   (empty matrix)
    //   (no vertices)
    //   compact of 0 vertices: [0, 2]
    //   compact of 3 vertices, no edges: [0, 5, 5, 5, 5]
    //   compact of (1,2) (1,3): [0, 5, 7, 8, 9, 2, 3, 1, 1]
    private static void demoEmpty() {
        new AdjacencyMatrixGraph(0, false).display();
        new AdjacencyListGraph(0, false).display();
        System.out.println("compact of 0 vertices: " + Arrays.toString(new AdjacencyListGraph(0, false).toCompactList()));
        System.out.println("compact of 3 vertices, no edges: "
                + Arrays.toString(new AdjacencyListGraph(3, true).toCompactList()));
        AdjacencyListGraph small = listOf(3, false, new int[][] {{1, 2}, {1, 3}});
        System.out.println("compact of (1,2) (1,3): " + Arrays.toString(small.toCompactList()));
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
}
