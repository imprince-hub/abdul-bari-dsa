package m33_graphs;

public class DfsDemo {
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
        throw new UnsupportedOperationException("TODO: lecture 10");
    }

    // A tree (undirected matrix, 7 vertices): (1,2) (1,3) (1,4) (2,5) (2,6) (3,7). Expected:
    //   tree dfs(1) = [1, 2, 5, 6, 3, 7, 4]
    //   tree bfs(1) = [1, 2, 3, 4, 5, 6, 7]
    // On a tree, DFS is preorder and BFS is level order (m27/m28).
    // then an empty line
    private static void demoDfsTree() {
        throw new UnsupportedOperationException("TODO: lecture 10");
    }

    // The 6-vertex graph as an AdjacencyListGraph with the edges added in REVERSE order, like
    // BfsDemo.demoBfsEdgeOrder. Expected:
    //   dfs(1) = [1, 3, 4, 6, 5, 2]
    //   dfs(4) = [4, 6, 5, 3, 1, 2]
    // Different order, still a valid DFS: neighbour order decides which branch goes first.
    // then an empty line
    private static void demoDfsEdgeOrder() {
        throw new UnsupportedOperationException("TODO: lecture 10");
    }

    // Directed matrix, 4 vertices: 1->2 2->3 3->1 3->4. Expected:
    //   directed dfs(1) = [1, 2, 3, 4]
    //   directed dfs(3) = [3, 1, 2, 4]
    //   directed dfs(4) = [4]
    // then an empty line
    private static void demoDfsDirected() {
        throw new UnsupportedOperationException("TODO: lecture 10");
    }

    // The 6-vertex graph in new AdjacencyMatrixGraph(7, false) (7 has no edges), then one vertex. Expected:
    //   7 vertices: dfs(1) = [1, 2, 4, 3, 5, 6], dfs(7) = [7]
    //   one vertex: dfs(1) = [1]
    // then an empty line
    private static void demoDfsNotConnected() {
        throw new UnsupportedOperationException("TODO: lecture 10");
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
        throw new UnsupportedOperationException("TODO: lecture 10");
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
        throw new UnsupportedOperationException("TODO: lecture 10");
    }

    // 500 random matrix graphs, new Random(42), built like BfsDemo.demoBfsRandomCheck. For every start s,
    // dfs and dfsRecursive must give the same array. Expected:
    //   random check: 500 graphs, 0 failures
    private static void demoDfsRandomCheck() {
        throw new UnsupportedOperationException("TODO: lecture 10");
    }
}
