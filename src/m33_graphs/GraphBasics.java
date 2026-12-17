package m33_graphs;

import java.util.ArrayList;
import java.util.List;

// A graph stored the way lecture 1 defines it: G = (V, E).
// V is the vertices 1..vertexCount, E is a plain list of edges. No matrix or adjacency list yet:
// those are lectures 5 and 6 (Representations of Graph / DiGraph), and they get their own classes.
// This class lets you check the lecture 1 to 4 terms on real graphs: degree, indegree, outdegree,
// self loop, parallel edges, simple graph, and the spanning tree counts.
// Self loops and parallel edges are allowed on purpose, so a non-simple graph can be built and detected.
//
// New in m33, Introduction to Graphs and Graph Types:
//   degree, inDegree, outDegree, hasSelfLoop, hasParallelEdges, isSimple, display (lectures 1 to 3)
//   spanningTreeEdgeCount, spanningTreeUpperBound (lecture 4, Spanning Tree)
public final class GraphBasics {
    private final int vertexCount;   // vertices are 1..vertexCount
    private final boolean directed;
    private final List<Edge> edges;  // E, in the order addEdge was called

    // Cases:
    //   vertexCount < 0 throws IllegalArgumentException("vertexCount must not be negative")
    //   vertexCount 0 is allowed: an empty graph, addEdge always fails
    public GraphBasics(int vertexCount, boolean directed) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("vertexCount must not be negative");
        }
        this.vertexCount = vertexCount;
        this.directed = directed;
        this.edges = new ArrayList<>();
    }

    public int vertexCount() {
        return vertexCount;
    }

    public int edgeCount() {
        return edges.size();
    }

    public boolean isDirected() {
        return directed;
    }

    // Adds edge (u, v). Directed: u -> v. Undirected: u - v.
    // u == v (self loop) and an edge that is already there (parallel edge) are both allowed.
    // Cases: u or v outside 1..vertexCount: checkVertex throws, and nothing is added.
    public void addEdge(int u, int v) {
        checkVertex(u);
        checkVertex(v);
        edges.add(new Edge(u, v));
    }

    // Undirected graphs only: number of edges touching v. A self loop (v, v) counts 2, because both
    // its ends touch v. So the sum of all degrees is always 2 * edgeCount() (the demo checks that).
    // Cases:
    //   directed graph throws IllegalStateException("degree is for undirected graphs, use inDegree/outDegree")
    //   v outside 1..vertexCount: checkVertex throws
    public int degree(int v) {
        if (directed) {
            throw new IllegalStateException("degree is for undirected graphs, use inDegree/outDegree");
        }
        checkVertex(v);
        int degree = 0;
        for (Edge e : edges) {
            if (e.from == v) {
                degree++;
            }
            if (e.to == v) {
                degree++;
            }
        }
        return degree;
    }

    // Directed graphs only: number of edges coming into v (edges with to == v).
    // Cases:
    //   undirected graph throws IllegalStateException("inDegree is for directed graphs, use degree")
    //   v outside 1..vertexCount: checkVertex throws
    public int inDegree(int v) {
        if (!directed) {
            throw new IllegalStateException("inDegree is for directed graphs, use degree");
        }
        checkVertex(v);
        int inDegree = 0;
        for (Edge e : edges) {
            if (e.to == v) {
                inDegree++;
            }
        }
        return inDegree;
    }

    // Directed graphs only: number of edges going out of v (edges with from == v).
    // Cases:
    //   undirected graph throws IllegalStateException("outDegree is for directed graphs, use degree")
    //   v outside 1..vertexCount: checkVertex throws
    public int outDegree(int v) {
        if (!directed) {
            throw new IllegalStateException("outDegree is for directed graphs, use degree");
        }
        checkVertex(v);
        int outDegree = 0;
        for (Edge e : edges) {
            if (e.from == v) {
                outDegree++;
            }
        }
        return outDegree;
    }

    // true if some edge has from == to.
    public boolean hasSelfLoop() {
        for (Edge e : edges) {
            if (e.from == e.to) {
                return true;
            }
        }
        return false;
    }

    // true if two edges in the list join the same two vertices. Lecture 1's rule, for BOTH graph types:
    //   1 -> 2 twice: parallel.
    //   1 -> 2 and 2 -> 1: parallel too (the lecture calls these parallel edges in a digraph; some textbooks
    //   call them "antiparallel" and do not count them, but this repo follows the course).
    //   Undirected (1, 2) and (2, 1): parallel (same edge, written the other way).
    //   Two self loops on the same vertex are parallel too.
    // So the direction never matters here, and one check works for directed and undirected.
    // Variables: int i, int j (compare every pair once, j starts at i + 1). O(e^2) is fine here.
    public boolean hasParallelEdges() {
        for (int i = 0; i < edges.size(); i++) {
            Edge a = edges.get(i);
            for (int j = i + 1; j < edges.size(); j++) {
                Edge b = edges.get(j);
                boolean sameWay = a.from == b.from && a.to == b.to;
                boolean oppositeWay = a.from == b.to && a.to == b.from;
                if (sameWay || oppositeWay) {
                    return true;
                }
            }
        }
        return false;
    }

    // Simple graph: no self loop and no parallel edges.
    public boolean isSimple() {
        return !hasParallelEdges() && !hasSelfLoop();
    }

    // Prints a label line and then each edge, like:
    //   undirected, 5 vertices, 6 edges
    //   (1, 2) (1, 3) (2, 3) (2, 4) (3, 5) (4, 5)
    // Directed uses "->": 1->2 1->3 ...
    // An empty edge list prints the first line and then "(no edges)".
    public void display() {
        String type = directed ? "directed" : "undirected";
        System.out.println(type + ", " + vertexCount + " vertices, " + edgeCount() + " edges");
        if (edges.isEmpty()) {
            System.out.println("(no edges)");
            return;
        }
        StringBuilder line = new StringBuilder();
        for (Edge e : edges) {
            if (!line.isEmpty()) {
                line.append(' ');
            }
            if (directed) {
                line.append(e.from).append("->").append(e.to);
            } else {
                line.append('(').append(e.from).append(", ").append(e.to).append(')');
            }
        }
        System.out.println(line);
    }

    // Lecture 4. A spanning tree of a connected graph with n vertices keeps all n vertices and exactly n - 1 edges.
    // Cases:
    //   vertexCount < 1 throws IllegalArgumentException("vertexCount must be at least 1")
    //   vertexCount 1 gives 0 (one vertex, no edges, is already a tree)
    public static int spanningTreeEdgeCount(int vertexCount) {
        if (vertexCount < 1) {
            throw new IllegalArgumentException("vertexCount must be at least 1");
        }
        return vertexCount - 1;
    }

    // Lecture 4. Upper bound on the number of spanning trees: choose n - 1 of the e edges, C(e, n - 1).
    // It is only an upper bound, because some choices make a cycle and are not trees
    // (the lecture subtracts those cycles by hand).
    // Compute C(e, r) with r = n - 1 in a loop, not with factorials (factorials overflow at 21!):
    //   result = 1; for i = 0..r-1: result = result * (e - i) / (i + 1)
    // The division is always exact at each step. Use Math.multiplyExact so an overflow throws
    // ArithmeticException instead of giving a wrong number. result * (e - i) can overflow just before the
    // division brings it back down, so a few answers close to Long.MAX_VALUE also throw (12 of the 1775 checked
    // for n up to 25, e up to 70). It never returns a wrong number.
    // Cases:
    //   vertexCount < 1 throws IllegalArgumentException("vertexCount must be at least 1")
    //   edgeCount < 0 throws IllegalArgumentException("edgeCount must not be negative")
    //   edgeCount < vertexCount - 1 gives 0 (too few edges, the graph cannot be connected)
    //   vertexCount 1 gives 1 (C(e, 0) = 1: the single vertex is the tree)
    // Variables: int r = vertexCount - 1, long result, int i.
    public static long spanningTreeUpperBound(int vertexCount, int edgeCount) {
        if (vertexCount < 1) {
            throw new IllegalArgumentException("vertexCount must be at least 1");
        }
        if (edgeCount < 0) {
            throw new IllegalArgumentException("edgeCount must not be negative");
        }
        int r = vertexCount - 1;
        if (edgeCount < r) {
            return 0;
        }
        long result = 1;
        for (int i = 0; i < r; i++) {
            result = Math.multiplyExact(result, edgeCount - i) / (i + 1);
        }
        return result;
    }

    // throws IllegalArgumentException("vertex out of range: " + v) if v is not in 1..vertexCount
    private void checkVertex(int v) {
        if (v < 1 || v > vertexCount) {
            throw new IllegalArgumentException("vertex out of range: " + v);
        }
    }
}
