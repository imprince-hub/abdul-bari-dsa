package m33_graphs;

// Lecture 11: the lecture's use of disjoint sets, finding a cycle in an UNDIRECTED graph.
// Start with every vertex in its own set. For each edge (u, v): if u and v are already in the same set,
// this edge closes a cycle; otherwise union them. (Kruskal's spanning tree in a later module uses the same idea.)
// Only for undirected graphs: in a digraph, 1->2 and 2->1 would look like a cycle this way too.
public final class GraphCycles {
    private GraphCycles() {
    }

    // edges: each row is {u, v}, vertices 1..vertexCount. Use a DisjointSet; union already returns false when
    // u and v are in the same set, so the loop needs only one if. A self loop (1, 1) counts as a cycle.
    // edges null throws NullPointerException("edges must not be null").
    // A vertex outside 1..vertexCount: let DisjointSet throw its IllegalArgumentException.
    public static boolean hasCycle(int vertexCount, int[][] edges) {
        if (edges == null) {
            throw new NullPointerException("edges must not be null");
        }
        DisjointSet sets = new DisjointSet(vertexCount);
        for (int[] edge : edges) {
            if (!sets.union(edge[0], edge[1])) {
                return true;
            }
        }
        return false;
    }
}
