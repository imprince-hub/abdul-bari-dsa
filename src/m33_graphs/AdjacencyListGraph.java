package m33_graphs;

import java.util.ArrayList;
import java.util.List;

// Lectures 5 and 6 (Representations of Graph / DiGraph): adjacency list, plus the compact list.
// The lecture uses an array of linked lists: one list per vertex, holding its adjacent vertices.
// Here: adjacency.get(v) is that list, for v = 1..n; adjacency.get(0) is an empty list that is never used.
//   Undirected: addEdge(u, v) appends v to u's list and u to v's list, so the lists hold 2e entries.
//   Directed:   addEdge(u, v) appends only v to u's list, so the lists hold e entries.
// Space O(n + e). degree/outDegree is O(1) (list size), hasEdge is O(degree), inDegree is O(n + e).
// Same rules as AdjacencyMatrixGraph (no self loop, no duplicate u -> v; a digraph may have u -> v and v -> u),
// so both give the same graph.
public final class AdjacencyListGraph implements Graph {
    private final int vertexCount;
    private final boolean directed;
    private final List<List<Integer>> adjacency;   // adjacency.get(v), v = 1..n
    private int edgeCount;                         // an undirected edge counts once, not twice

    // Cases: vertexCount < 0 throws IllegalArgumentException("vertexCount must not be negative")
    // Creates vertexCount + 1 empty lists (index 0 included, so get(v) works for v = 1..n).
    public AdjacencyListGraph(int vertexCount, boolean directed) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("vertexCount must not be negative");
        }
        this.vertexCount = vertexCount;
        this.directed = directed;
        this.adjacency = new ArrayList<>();
        for (int v = 0; v <= vertexCount; v++) {
            adjacency.add(new ArrayList<>());
        }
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

    // Same cases and messages as AdjacencyMatrixGraph.addEdge:
    //   u or v out of range: checkVertex throws
    //   u == v throws IllegalArgumentException("self loop not allowed: " + u)
    //   edge already there throws IllegalArgumentException("edge already exists: " + u + ", " + v)
    public void addEdge(int u, int v) {
        checkVertex(u);
        checkVertex(v);
        if (u == v) {
            throw new IllegalArgumentException("self loop not allowed: " + u);
        }
        if (adjacency.get(u).contains(v)) {
            throw new IllegalArgumentException("edge already exists: " + u + ", " + v);
        }
        adjacency.get(u).add(v);
        if (!directed) {
            adjacency.get(v).add(u);
        }
        edgeCount++;
    }

    // Search u's list for v. Cases: u or v out of range: checkVertex throws
    public boolean hasEdge(int u, int v) {
        checkVertex(u);
        checkVertex(v);
        return adjacency.get(u).contains(v);
    }

    // Copy of u's list as an int[], in the order the edges were added.
    @Override
    public int[] neighbors(int u) {
        checkVertex(u);
        List<Integer> list = adjacency.get(u);
        int[] result = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }
        return result;
    }

    // Undirected only: size of v's list. Same IllegalStateException message as AdjacencyMatrixGraph.degree.
    public int degree(int v) {
        if (directed) {
            throw new IllegalStateException("degree is for undirected graphs, use inDegree/outDegree");
        }
        checkVertex(v);
        return adjacency.get(v).size();
    }

    // Directed only: how many lists contain v (the list only stores out-edges, so this walks all of them).
    // Same IllegalStateException message as AdjacencyMatrixGraph.inDegree.
    public int inDegree(int v) {
        if (!directed) {
            throw new IllegalStateException("inDegree is for directed graphs, use degree");
        }
        checkVertex(v);
        int count = 0;
        for (List<Integer> list : adjacency) {
            if (list.contains(v)) {
                count++;
            }
        }
        return count;
    }

    // Directed only: size of v's list. Same IllegalStateException message as AdjacencyMatrixGraph.outDegree.
    public int outDegree(int v) {
        if (!directed) {
            throw new IllegalStateException("outDegree is for directed graphs, use degree");
        }
        checkVertex(v);
        return adjacency.get(v).size();
    }

    // Prints one line per vertex 1..n, like:
    //   1: 2 3
    //   2: 1 4
    //   5:
    // (a vertex with no neighbours prints "5:" with nothing after it). 0 vertices prints "(no vertices)".
    public void display() {
        if (vertexCount == 0) {
            System.out.println("(no vertices)");
            return;
        }
        for (int u = 1; u <= vertexCount; u++) {
            StringBuilder row = new StringBuilder();
            row.append(u).append(':');
            for (int v : adjacency.get(u)) {
                row.append(' ').append(v);
            }
            System.out.println(row);
        }
    }

    // Lecture 5, compact list: the whole adjacency list packed into one int array.
    // Layout (index 0 never used, like the lecture's 1-based arrays):
    //   compact[v] for v = 1..n   = index where v's neighbours start
    //   compact[n + 1]            = compact.length (end marker, so v = n works like every other v)
    //   compact[n + 2 ..]         = neighbours of 1, then neighbours of 2, ... in list order
    // So v's neighbours are compact[compact[v]] .. compact[compact[v + 1] - 1].
    // Length = n + 2 + (number of list entries): 2e undirected, e directed.
    // Example, undirected, 3 vertices, edges (1,2) (1,3):  lists 1: 2 3, 2: 1, 3: 1
    //   index:   0  1  2  3  4  5  6  7  8
    //   value:   0  5  7  8  9  2  3  1  1
    // Variables: int[] compact, int next (next free neighbour index, starts at n + 2), int u (the vertex),
    //   int v (each neighbour of u), like display and neighbors.
    public int[] toCompactList() {
        int entries = 0;
        for (List<Integer> list : adjacency) {
            entries += list.size();
        }
        int[] compact = new int[vertexCount + entries + 2];
        int next = vertexCount + 2;
        for (int u = 1; u <= vertexCount; u++) {
            compact[u] = next;
            for (int v : adjacency.get(u)) {
                compact[next++] = v;
            }
        }
        compact[vertexCount + 1] = compact.length;
        return compact;
    }

    // throws IllegalArgumentException("vertex out of range: " + v) if v is not in 1..vertexCount
    private void checkVertex(int v) {
        if (v < 1 || v > vertexCount) {
            throw new IllegalArgumentException("vertex out of range: " + v);
        }
    }
}
