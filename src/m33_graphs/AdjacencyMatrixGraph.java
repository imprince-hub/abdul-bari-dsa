package m33_graphs;

// Lectures 5 and 6 (Representations of Graph / DiGraph): adjacency matrix.
// A is (n + 1) x (n + 1), row 0 and column 0 never used, so A[u][v] lines up with the lecture's 1-based vertices.
// A[u][v] = 1 if there is an edge from u to v, else 0.
//   Undirected: addEdge(u, v) sets A[u][v] and A[v][u], so the matrix is symmetric.
//   Directed:   addEdge(u, v) sets only A[u][v]. Row sum = outdegree, column sum = indegree.
// Space O(n^2) whatever the number of edges. hasEdge is O(1), neighbors and degree are O(n).
// No self loops and no duplicate edge (the same u -> v twice): a 0/1 matrix cannot store a duplicate.
// A digraph may have both u -> v and v -> u (lecture 1 calls that pair parallel edges); the matrix stores them
// in two different cells, so they are allowed.
public final class AdjacencyMatrixGraph implements Graph {
    private final int vertexCount;
    private final boolean directed;
    private final int[][] matrix;   // matrix[1..n][1..n]
    private int edgeCount;          // an undirected edge counts once, not twice

    // Cases: vertexCount < 0 throws IllegalArgumentException("vertexCount must not be negative")
    public AdjacencyMatrixGraph(int vertexCount, boolean directed) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("vertexCount must not be negative");
        }
        this.vertexCount = vertexCount;
        this.directed = directed;
        this.matrix = new int[vertexCount + 1][vertexCount + 1];
    }

    @Override
    public int vertexCount() {
        return vertexCount;
    }

    @Override
    public boolean isDirected() {
        return directed;
    }

    public int edgeCount() {
        return edgeCount;
    }

    // Cases (check in this order, nothing changes when one throws):
    //   u or v out of range: checkVertex throws
    //   u == v throws IllegalArgumentException("self loop not allowed: " + u)
    //   edge already there throws IllegalArgumentException("edge already exists: " + u + ", " + v)
    //     (undirected: addEdge(2, 1) after addEdge(1, 2) is the same edge, so it throws too)
    public void addEdge(int u, int v) {
        checkVertex(u);
        checkVertex(v);
        if (u == v) {
            throw new IllegalArgumentException("self loop not allowed: " + u);
        }
        if (matrix[u][v] == 1) {
            throw new IllegalArgumentException("edge already exists: " + u + ", " + v);
        }
        matrix[u][v] = 1;
        if (!directed) {
            matrix[v][u] = 1;
        }
        edgeCount++;
    }

    // Cases: u or v out of range: checkVertex throws
    public boolean hasEdge(int u, int v) {
        checkVertex(u);
        checkVertex(v);
        return matrix[u][v] == 1;
    }

    // Scan row u, v = 1..n, collect every v with A[u][v] == 1 (the lecture's BFS loop). Increasing order comes
    // free from the scan.
    // Variables: int count (first pass, to size the array), int[] result, int k (next free index in result).
    @Override
    public int[] neighbors(int u) {
        checkVertex(u);
        int count = 0;
        for (int v = 1; v <= vertexCount; v++) {
            if (matrix[u][v] == 1) {
                count++;
            }
        }
        int[] result = new int[count];
        int k = 0;
        for (int v = 1; v <= vertexCount; v++) {
            if (matrix[u][v] == 1) {
                result[k++] = v;
            }
        }
        return result;
    }

    // Undirected only: row sum of v.
    // Directed graph throws IllegalStateException("degree is for undirected graphs, use inDegree/outDegree")
    public int degree(int v) {
        if (directed) {
            throw new IllegalStateException("degree is for undirected graphs, use inDegree/outDegree");
        }
        checkVertex(v);
        int count = 0;
        for (int j = 1; j <= vertexCount; j++) {
            if (matrix[v][j] == 1) {
                count++;
            }
        }
        return count;
    }

    // Directed only: column sum of v.
    // Undirected graph throws IllegalStateException("inDegree is for directed graphs, use degree")
    public int inDegree(int v) {
        if (!directed) {
            throw new IllegalStateException("inDegree is for directed graphs, use degree");
        }
        checkVertex(v);
        int count = 0;
        for (int j = 1; j <= vertexCount; j++) {
            if (matrix[j][v] == 1) {
                count++;
            }
        }
        return count;
    }

    // Directed only: row sum of v.
    // Undirected graph throws IllegalStateException("outDegree is for directed graphs, use degree")
    public int outDegree(int v) {
        if (!directed) {
            throw new IllegalStateException("outDegree is for directed graphs, use degree");
        }
        checkVertex(v);
        int count = 0;
        for (int j = 1; j <= vertexCount; j++) {
            if (matrix[v][j] == 1) {
                count++;
            }
        }
        return count;
    }

    // Prints rows 1..n, values separated by one space, no row/column labels:
    //   0 1 1 0
    //   1 0 0 1
    // 0 vertices prints "(empty matrix)".
    public void display() {
        if (vertexCount == 0) {
            System.out.println("(empty matrix)");
            return;
        }
        for (int u = 1; u <= vertexCount; u++) {
            StringBuilder row = new StringBuilder();
            for (int v = 1; v <= vertexCount; v++) {
                if (v > 1) {
                    row.append(' ');
                }
                row.append(matrix[u][v]);
            }
            System.out.println(row);
        }
    }

    // throws IllegalArgumentException("vertex out of range: " + v) if v is not in 1..vertexCount
    private void checkVertex(int v) {
        if (v < 1 || v > vertexCount) {
            throw new IllegalArgumentException("vertex out of range: " + v);
        }
    }
}
