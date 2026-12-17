package m33_graphs;

public class GraphBasicsDemo {
    public static void main(String[] args) {
        demoUndirected();
        demoDirected();
        demoNotSimple();
        demoErrors();
        demoSpanningTree();
    }

    // Lecture 1. Undirected graph, 5 vertices, edges (1,2) (1,3) (2,3) (2,4) (3,5) (4,5).
    // display(), then one line per vertex like "degree(1) = 2", then the handshake check, then isSimple. Expected:
    //   undirected, 5 vertices, 6 edges
    //   (1, 2) (1, 3) (2, 3) (2, 4) (3, 5) (4, 5)
    //   degree(1) = 2
    //   degree(2) = 3
    //   degree(3) = 3
    //   degree(4) = 2
    //   degree(5) = 2
    //   sum of degrees = 12, 2 * edges = 12
    //   isSimple = true
    // then an empty line
    private static void demoUndirected() {
        GraphBasics graph = new GraphBasics(5, false);
        addEdges(graph, new int[][] {{1, 2}, {1, 3}, {2, 3}, {2, 4}, {3, 5}, {4, 5}});
        graph.display();
        int sum = 0;
        for (int v = 1; v <= graph.vertexCount(); v++) {
            int degree = graph.degree(v);
            sum += degree;
            System.out.println("degree(" + v + ") = " + degree);
        }
        System.out.println("sum of degrees = " + sum + ", 2 * edges = " + 2 * graph.edgeCount());
        System.out.println("isSimple = " + graph.isSimple());
        System.out.println();
    }

    // Lecture 1. Directed graph, 4 vertices, edges 1->2 1->3 2->3 3->4 4->1.
    // display(), then "v: in = .., out = .." per vertex, then the sums, then hasParallelEdges. Expected:
    //   directed, 4 vertices, 5 edges
    //   1->2 1->3 2->3 3->4 4->1
    //   1: in = 1, out = 2
    //   2: in = 1, out = 1
    //   3: in = 2, out = 1
    //   4: in = 1, out = 1
    //   sum of in = 5, sum of out = 5, edges = 5
    // then add 3->2 (opposite of 2->3) and print:
    //   after addEdge(3, 2): hasParallelEdges = true
    // 2->3 and 3->2 are parallel edges by the lecture's rule, so this digraph is no longer simple.
    // then an empty line
    private static void demoDirected() {
        GraphBasics graph = new GraphBasics(4, true);
        addEdges(graph, new int[][] {{1, 2}, {1, 3}, {2, 3}, {3, 4}, {4, 1}});
        graph.display();
        int sumIn = 0;
        int sumOut = 0;
        for (int v = 1; v <= graph.vertexCount(); v++) {
            int in = graph.inDegree(v);
            int out = graph.outDegree(v);
            sumIn += in;
            sumOut += out;
            System.out.println(v + ": in = " + in + ", out = " + out);
        }
        System.out.println("sum of in = " + sumIn + ", sum of out = " + sumOut + ", edges = " + graph.edgeCount());
        graph.addEdge(3, 2);
        System.out.println("after addEdge(3, 2): hasParallelEdges = " + graph.hasParallelEdges());
        System.out.println();
    }

    // Lecture 1. Undirected, 2 vertices, edges (1,1) (1,2) (2,1): a self loop and a parallel pair
    // written in opposite order. Expected:
    //   undirected, 2 vertices, 3 edges
    //   (1, 1) (1, 2) (2, 1)
    //   degree(1) = 4, degree(2) = 2
    //   hasSelfLoop = true, hasParallelEdges = true, isSimple = false
    // degree(1) is 4: the self loop counts 2, each of the two parallel edges counts 1.
    // then an empty line
    private static void demoNotSimple() {
        GraphBasics graph = new GraphBasics(2, false);
        addEdges(graph, new int[][] {{1, 1}, {1, 2}, {2, 1}});
        graph.display();
        System.out.println("degree(1) = " + graph.degree(1) + ", degree(2) = " + graph.degree(2));
        System.out.println("hasSelfLoop = " + graph.hasSelfLoop() + ", hasParallelEdges = " + graph.hasParallelEdges()
                + ", isSimple = " + graph.isSimple());
        System.out.println();
    }

    // Each wrong call in its own try/catch, printing the exception's class name and message. Expected:
    //   new GraphBasics(-1, false): IllegalArgumentException: vertexCount must not be negative
    //   addEdge(1, 6) on 5 vertices: IllegalArgumentException: vertex out of range: 6
    //   addEdge(0, 1) on 5 vertices: IllegalArgumentException: vertex out of range: 0
    //   degree(1) on directed: IllegalStateException: degree is for undirected graphs, use inDegree/outDegree
    //   inDegree(1) on undirected: IllegalStateException: inDegree is for directed graphs, use degree
    //   empty graph (0 vertices): edges = 0, isSimple = true
    // then display() of that empty graph:
    //   undirected, 0 vertices, 0 edges
    //   (no edges)
    // then an empty line
    private static void demoErrors() {
        GraphBasics undirected = new GraphBasics(5, false);
        GraphBasics directed = new GraphBasics(5, true);
        printError("new GraphBasics(-1, false)", () -> new GraphBasics(-1, false));
        printError("addEdge(1, 6) on 5 vertices", () -> undirected.addEdge(1, 6));
        printError("addEdge(0, 1) on 5 vertices", () -> undirected.addEdge(0, 1));
        printError("degree(1) on directed", () -> directed.degree(1));
        printError("inDegree(1) on undirected", () -> undirected.inDegree(1));
        GraphBasics empty = new GraphBasics(0, false);
        System.out.println("empty graph (0 vertices): edges = " + empty.edgeCount() + ", isSimple = " + empty.isSimple());
        empty.display();
        System.out.println();
    }

    // Lecture 4. Expected:
    //   spanningTreeEdgeCount(6) = 5
    //   spanningTreeEdgeCount(1) = 0
    //   spanningTreeUpperBound(4, 6) = 20
    //   spanningTreeUpperBound(4, 3) = 1
    //   spanningTreeUpperBound(4, 2) = 0
    //   spanningTreeUpperBound(1, 0) = 1
    //   spanningTreeUpperBound(60, 1770): ArithmeticException: long overflow
    //   spanningTreeEdgeCount(0): IllegalArgumentException: vertexCount must be at least 1
    // (4, 6) is the complete graph on 4 vertices: 20 ways to pick 3 of 6 edges, 4 of them are triangles (cycles),
    // so the real count is 20 - 4 = 16. (4, 3) is a graph that is already a tree: exactly 1.
    private static void demoSpanningTree() {
        System.out.println("spanningTreeEdgeCount(6) = " + GraphBasics.spanningTreeEdgeCount(6));
        System.out.println("spanningTreeEdgeCount(1) = " + GraphBasics.spanningTreeEdgeCount(1));
        System.out.println("spanningTreeUpperBound(4, 6) = " + GraphBasics.spanningTreeUpperBound(4, 6));
        System.out.println("spanningTreeUpperBound(4, 3) = " + GraphBasics.spanningTreeUpperBound(4, 3));
        System.out.println("spanningTreeUpperBound(4, 2) = " + GraphBasics.spanningTreeUpperBound(4, 2));
        System.out.println("spanningTreeUpperBound(1, 0) = " + GraphBasics.spanningTreeUpperBound(1, 0));
        printError("spanningTreeUpperBound(60, 1770)", () -> GraphBasics.spanningTreeUpperBound(60, 1770));
        printError("spanningTreeEdgeCount(0)", () -> GraphBasics.spanningTreeEdgeCount(0));
    }

    private static void addEdges(GraphBasics graph, int[][] edges) {
        for (int[] edge : edges) {
            graph.addEdge(edge[0], edge[1]);
        }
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
