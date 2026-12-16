<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #882 — Reachable Nodes In Subdivided Graph

### *Graphs & Shortest Path · Graph Theory, Heap (Priority Queue), Shortest Path, Dijkstra's Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#882** | 🔴 Hard | Graph Theory, Heap (Priority Queue), Shortest Path, Dijkstra's Algorithm | [`Solution0882_ReachableNodesInSubdividedGraph_Approach1.java`](./Solution0882_ReachableNodesInSubdividedGraph_Approach1.java) · [`Solution0882_ReachableNodesInSubdividedGraph_Approach2.java`](./Solution0882_ReachableNodesInSubdividedGraph_Approach2.java) | [Open Problem](https://leetcode.com/problems/reachable-nodes-in-subdivided-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an undirected graph (the **"original graph"**) with `n` nodes labeled from `0` to `n - 1`. You decide to **subdivide** each edge in the graph into a chain of nodes, with the number of new nodes varying between each edge.

The graph is given as a 2D array of `edges` where `edges[i] = [u_i, v_i, cnt_i]` indicates that there is an edge between nodes `u_i` and `v_i` in the original graph, and `cnt_i` is the total number of new nodes that you will **subdivide** the edge into. Note that `cnt_i == 0` means you will not subdivide the edge.

To **subdivide** the edge `[u_i, v_i]`, replace it with `(cnt_i + 1)` new edges and `cnt_i` new nodes. The new nodes are `x_1`, `x_2`, ..., `x_cnti`, and the new edges are `[u_i, x_1]`, `[x_1, x_2]`, `[x_2, x_3]`, ..., `[x_cnti-1, x_cnti]`, `[x_cnti, v_i]`.

In this **new graph** , you want to know how many nodes are **reachable** from the node `0`, where a node is **reachable** if the distance is `maxMoves` or less.

Given the original graph and `maxMoves`, return _the number of nodes that are**reachable** from node _`0` _in the new graph_.

**Example 1:**

![](./images/lc_0882_reachable_nodes_in_subdivided_graph_img1.png)
    
    
    **Input:** edges = [[0,1,10],[0,2,1],[1,2,2]], maxMoves = 6, n = 3
    **Output:** 13
    **Explanation:** The edge subdivisions are shown in the image above.
    The nodes that are reachable are highlighted in yellow.
    

**Example 2:**
    
    
    **Input:** edges = [[0,1,4],[1,2,6],[0,2,8],[1,3,1]], maxMoves = 10, n = 4
    **Output:** 23
    

**Example 3:**
    
    
    **Input:** edges = [[1,2,4],[1,4,5],[1,3,1],[2,3,4],[3,4,5]], maxMoves = 17, n = 5
    **Output:** 1
    **Explanation:** Node 0 is disconnected from the rest of the graph, so only node 0 is reachable.
    

**Constraints:**

  * `0 <= edges.length <= min(n * (n - 1) / 2, 10^4)`
  * `edges[i].length == 3`
  * `0 <= u_i < v_i < n`
  * There are **no multiple edges** in the graph.
  * `0 <= cnt_i <= 10^4`
  * `0 <= maxMoves <= 10^9`
  * `1 <= n <= 3000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0882_ReachableNodesInSubdividedGraph_Approach1.java`](./Solution0882_ReachableNodesInSubdividedGraph_Approach1.java)

```java
import java.util.*;

public class Solution0882_ReachableNodesInSubdividedGraph_Approach1 {
    public int reachableNodes(int[][] edges, int M, int N) {
        Map<Integer, Map<Integer, Integer>> graph = new HashMap();
        for (int[] edge: edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            graph.computeIfAbsent(u, x->new HashMap()).put(v, w);
            graph.computeIfAbsent(v, x->new HashMap()).put(u, w);
        }

        PriorityQueue<ANode> pq = new PriorityQueue<ANode>(
            (a, b) -> Integer.compare(a.dist, b.dist));
        pq.offer(new ANode(0, 0));

        Map<Integer, Integer> dist = new HashMap();
        dist.put(0, 0);
        Map<Integer, Integer> used = new HashMap();
        int ans = 0;

        while (!pq.isEmpty()) {
            ANode anode = pq.poll();
            int node = anode.node;
            int d = anode.dist;

            if (d > dist.getOrDefault(node, 0)) continue;
            // Each node is only visited once.  We've reached
            // a node in our original graph.
            ans++;

            if (!graph.containsKey(node)) continue;
            for (int nei: graph.get(node).keySet()) {
                // M - d is how much further we can walk from this node;
                // weight is how many new nodes there are on this edge.
                // v is the maximum utilization of this edge.
                int weight = graph.get(node).get(nei);
                int v = Math.min(weight, M - d);
                used.put(N * node + nei, v);

                // d2 is the total distance to reach 'nei' (neighbor) node
                // in the original graph.
                int d2 = d + weight + 1;
                if (d2 < dist.getOrDefault(nei, M+1)) {
                    pq.offer(new ANode(nei, d2));
                    dist.put(nei, d2);
                }
            }
        }

        // At the end, each edge (u, v, w) can be used with a maximum
        // of w new nodes: a max of used[u, v] nodes from one side,
        // and used[v, u] nodes from the other.
        // [We use the encoding (u, v) = u * N + v.]
        for (int[] edge: edges) {
            ans += Math.min(edge[2], used.getOrDefault(edge[0] * N + edge[1], 0) +
                                     used.getOrDefault(edge[1] * N + edge[0], 0) );
        }

        return ans;
    }
}

class ANode {
    int node, dist;
    ANode(int n, int d) {
        node = n;
        dist = d;
    }
}
```

### 💡 Approach 2: 🌟 Reachable Nodes🚀 100% working ✨ — [`Solution0882_ReachableNodesInSubdividedGraph_Approach2.java`](./Solution0882_ReachableNodesInSubdividedGraph_Approach2.java)

#### 📝 Explanation

**🔮 Intuition**

Imagine each edge between two nodes is like a long road broken into tiny segments (subdivided nodes).
You start at node 0 with a limited number of steps (maxMoves).
Your goal is to walk through as many original nodes and subdivided nodes as possible.
This feels like Dijkstra’s shortest path, but instead of minimizing distance, we are maximizing how many nodes we can reach within a step budget.

**🛠️ Approach**

Graph Representation

Store the graph as an adjacency list where each edge (u, v, cost) means: to fully cross from u to v, you need cost + 1 moves.

We only keep cost here, representing the number of subdivided nodes.

Max-Heap (Priority Queue) Search

Use a max-heap (PriorityQueue) to always expand the node with the most moves left.

This ensures we first explore paths that allow us to reach further.

Visiting Nodes

When we pop a node from the heap, if it’s not visited yet, mark it as visited with the remaining moves.

Count the original node as reachable.

For every neighbor:

If we have enough moves left (movesLeft > cost), push it into the heap with updated moves (movesLeft - cost - 1).

Counting Subdivided Nodes

After traversal, for each edge (u, v, cost):

Check how many moves were left when we reached u and v.

The total subdivided nodes reachable on that edge = min(cost, a + b), where a and b are remaining moves from both ends.

Add this to the total answer.

Return the Total

Original nodes reached + subdivided nodes reached = final answer.

**⏱️ Time Complexity**

Building the graph: O(E)

Traversal with priority queue: O(E log V) (each edge processed at most once per endpoint)

Edge contribution counting: O(E)

Overall: O(E log V)

**Space Complexity**

Graph storage: O(V + E)

Visited map + priority queue: O(V + E)

Overall: O(V + E)

_Explanation source: [original post](https://leetcode.com/problems/reachable-nodes-in-subdivided-graph/solutions/7157621/)_

```java
import java.util.*;

public class Solution0882_ReachableNodesInSubdividedGraph_Approach2 {
    public int reachableNodes(int[][] edges, int maxMoves, int n) {
        List<List<int[]>> adj = new ArrayList<>(n);
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            adj.get(edge[0]).add(new int[]{edge[1], edge[2]});
            adj.get(edge[1]).add(new int[]{edge[0], edge[2]});
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[1], a[1]));
        pq.offer(new int[]{0, maxMoves});
        Map<Integer, Integer> visited = new HashMap<>();
        int nodesReached = 0;

        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int u = curr[0], movesLeft = curr[1];
            if(visited.containsKey(u)) continue;
            
            visited.put(u, movesLeft);
            nodesReached++;

            for(int[] pair : adj.get(u)){
                int v = pair[0], cost = pair[1];
                if(!visited.containsKey(v) && movesLeft > cost){
                    pq.offer(new int[]{v, movesLeft - cost - 1});
                }
            }
        }

        for(int[] edge : edges){
            int a = visited.getOrDefault(edge[0], 0);
            int b = visited.getOrDefault(edge[1], 0);
            nodesReached += Math.min(edge[2], a + b);
        }
        return nodesReached;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0882_ReachableNodesInSubdividedGraph_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_0882_reachable_nodes_in_subdivided_graph/java/Solution0882_ReachableNodesInSubdividedGraph_Approach1Test.java)
- [`Solution0882_ReachableNodesInSubdividedGraph_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_0882_reachable_nodes_in_subdivided_graph/java/Solution0882_ReachableNodesInSubdividedGraph_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
