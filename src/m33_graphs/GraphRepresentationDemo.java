package m33_graphs;

public class GraphRepresentationDemo {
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
        throw new UnsupportedOperationException("TODO: lecture 5");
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
        throw new UnsupportedOperationException("TODO: lecture 5");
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
        throw new UnsupportedOperationException("TODO: lecture 6");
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
        throw new UnsupportedOperationException("TODO: lectures 5 and 6");
    }

    // 0 vertices for both, then a 3-vertex directed list with no edges, then the compact example from
    // the toCompactList comment. Expected:
    //   (empty matrix)
    //   (no vertices)
    //   compact of 0 vertices: [0, 2]
    //   compact of 3 vertices, no edges: [0, 5, 5, 5, 5]
    //   compact of (1,2) (1,3): [0, 5, 7, 8, 9, 2, 3, 1, 1]
    private static void demoEmpty() {
        throw new UnsupportedOperationException("TODO: lecture 5");
    }
}
