# 33. Graphs

Package: `m33_graphs` · 12 lectures · 4 done

Put this line at the top of every file in this folder:

```java
package m33_graphs;
```

## Introduction to Graphs and Graph Types

- [x] Introduction to Graph
- [x] Types of Graphs - 1
- [x] Types of Graphs - 2
- [x] Spanning Tree

## Graph Representations

- [ ] Representations of Graph
- [ ] Representations of DiGraph

## Graph Traversals

- [ ] Breadth First Search
- [ ] Breadth First Search Program
- [ ] Depth First Search
- [ ] Depth First Search Program

## Advanced Graph Operations

- [ ] Disjoint Subsets
- [ ] Disjoint Subsets - Improvements

## Code in this folder

| File | What it has |
|------|-------------|
| `Edge.java` | Introduction to Graphs and Graph Types (lectures 1 to 4), written by Claude. One edge `(from, to)`, public final fields, vertices numbered from 1 |
| `GraphBasics.java` | Introduction to Graphs and Graph Types (lectures 1 to 4), code complete. G = (V, E) as a plain edge list (matrix and adjacency list come in lectures 5 and 6). Self loops and parallel edges are allowed so a non-simple graph can be built. Written by Claude: constructor, `vertexCount()`, `edgeCount()`, `isDirected()`. Your code: `checkVertex` (`v < 1 || v > vertexCount`), `addEdge` (one `Edge` per call, even undirected), `degree` (two separate ifs, so a self loop counts 2; first `||` version counted it once), `inDegree` (`to == v`), `outDegree` (`from == v`; first version had the `to` check copied), `hasSelfLoop`, `isSimple` (`!hasParallelEdges() && !hasSelfLoop()`; first version had `!(A && B)`). Written by Claude on request: `hasParallelEdges` (every pair once, `sameWay || oppositeWay`; the course counts u->v and v->u as parallel in a digraph too, so direction never matters), `display` (header first, `(no edges)` with early return, edges on one line), `spanningTreeEdgeCount` (n - 1) and `spanningTreeUpperBound` (C(e, n - 1) in a loop with `Math.multiplyExact`; 0 when e < n - 1; checked against BigInteger for n up to 25, e up to 70, never a wrong number, 12 answers near `Long.MAX_VALUE` throw because the product overflows before the division). Tested: every expected output in the demo, self loops, `(1,2) (2,1)`, star graph, empty graph, vertices 0, 6, -3, `Integer.MAX_VALUE` |
| `GraphBasicsDemo.java` | `main()` calls `demoUndirected()`, `demoDirected()`, `demoNotSimple()`, `demoErrors()` and `demoSpanningTree()`, with helpers `addEdges(graph, edges)` and `printError(label, action)`. Expected output is in the comments above each method, and the real output matches it. The demo bodies were written by Claude on request |
| `Graph.java` | Lectures 5 to 8, written by Claude. Interface with `vertexCount()`, `isDirected()`, `neighbors(v)`, so `GraphSearch.bfs` runs on both representations |
| `AdjacencyMatrixGraph.java` | Graph Representations (lectures 5 and 6), skeleton by Claude, bodies to write. `int[n + 1][n + 1]` matrix, row and column 0 unused, simple graphs only (self loop and duplicate edge throw). Written by Claude: constructor, `vertexCount()`, `isDirected()`, `edgeCount()`. Your code: `checkVertex`, `addEdge`, `hasEdge`, `neighbors` (row scan, increasing order), `degree`, `inDegree` (column sum), `outDegree` (row sum), `display` |
| `AdjacencyListGraph.java` | Graph Representations (lectures 5 and 6), skeleton by Claude, bodies to write. `List<List<Integer>>`, index 0 unused, same rules and messages as the matrix. Written by Claude: constructor, `vertexCount()`, `isDirected()`, `edgeCount()`. Your code: `checkVertex`, `addEdge`, `hasEdge`, `neighbors` (insertion order), `degree`, `inDegree`, `outDegree`, `display`, `toCompactList` (layout in the comment above it) |
| `GraphSearch.java` | Graph Traversals (lectures 7 and 8), skeleton by Claude, body to write. `static int[] bfs(Graph g, int start)`: the lecture's queue BFS, mark on enqueue, returns visit order of reachable vertices. DFS goes here later |
| `GraphRepresentationDemo.java` | `main()` calls `demoMatrix()`, `demoList()`, `demoDirected()`, `demoErrors()` and `demoEmpty()`. Expected output is in the comments above each method; bodies to write |
| `BfsDemo.java` | `main()` calls `demoBfsMatrix()`, `demoBfsEdgeOrder()`, `demoBfsDirected()`, `demoBfsNotConnected()`, `demoBfsErrors()`, `demoBfsLarge()` and `demoBfsRandomCheck()` (helper `roundFailures(random)`, `new Random(41)`). Expected output is in the comments above each method; bodies to write |

[Back to all modules](../../README.md)
