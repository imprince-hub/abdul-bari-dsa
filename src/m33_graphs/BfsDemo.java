package m33_graphs;

public class BfsDemo {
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
        throw new UnsupportedOperationException("TODO: lecture 8");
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
        throw new UnsupportedOperationException("TODO: lecture 8");
    }

    // Directed, 4 vertices, edges 1->2 2->3 3->1 3->4, as a matrix and as a list. Expected:
    //   directed bfs(1) = [1, 2, 3, 4] (list: [1, 2, 3, 4])
    //   directed bfs(2) = [2, 3, 1, 4]
    //   directed bfs(4) = [4]
    // 4 has no out-edges, so from 4 nothing else is reachable.
    // then an empty line
    private static void demoBfsDirected() {
        throw new UnsupportedOperationException("TODO: lecture 8");
    }

    // The 6-vertex undirected graph again, but new AdjacencyMatrixGraph(7, false): vertex 7 has no edges.
    // Then a graph with one vertex. Expected:
    //   7 vertices: bfs(1) = [1, 2, 3, 4, 5, 6], bfs(7) = [7]
    //   one vertex: bfs(1) = [1]
    // then an empty line
    private static void demoBfsNotConnected() {
        throw new UnsupportedOperationException("TODO: lecture 8");
    }

    // Each wrong call in its own try/catch. g is the 6-vertex matrix. Expected:
    //   bfs(null, 1): NullPointerException: graph must not be null
    //   bfs(g, 0): IllegalArgumentException: vertex out of range: 0
    //   bfs(g, 7) on 6 vertices: IllegalArgumentException: vertex out of range: 7
    //   bfs on 0 vertices, start 1: IllegalArgumentException: vertex out of range: 1
    // then an empty line
    private static void demoBfsErrors() {
        throw new UnsupportedOperationException("TODO: lecture 8");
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
        throw new UnsupportedOperationException("TODO: lecture 8");
    }

    // 500 random graphs, new Random(41): n = 1 + random.nextInt(12), directed = random.nextBoolean().
    // Build a matrix and a list with the same edges, adding each pair with random.nextInt(3) == 0, in the
    // order u = 1..n, v = 1..n (directed) or v = u + 1..n (undirected), skipping u == v.
    // That order makes every list come out sorted, so for every start s, bfs on the matrix must equal
    // bfs on the list, and the sorted list neighbours must equal the matrix neighbours. Count mismatches. Expected:
    //   random check: 500 graphs, 0 failures
    // Helper: private static int roundFailures(Random random), returns the mismatches of one graph.
    private static void demoBfsRandomCheck() {
        throw new UnsupportedOperationException("TODO: lecture 8");
    }
}
