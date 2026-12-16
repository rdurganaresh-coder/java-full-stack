<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2203 — Minimum Weighted Subgraph With the Required Paths

### *Graphs & Shortest Path · Graph Theory, Heap (Priority Queue), Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2203** | 🔴 Hard | Graph Theory, Heap (Priority Queue), Shortest Path | [`Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1.java`](./Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1.java) · [`Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach2.java`](./Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach2.java) · [`Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach3.java`](./Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` denoting the number of nodes of a **weighted directed** graph. The nodes are numbered from `0` to `n - 1`.

You are also given a 2D integer array `edges` where `edges[i] = [from_i, to_i, weight_i]` denotes that there exists a **directed** edge from `from_i` to `to_i` with weight `weight_i`.

Lastly, you are given three **distinct** integers `src1`, `src2`, and `dest` denoting three distinct nodes of the graph.

Return _the**minimum weight** of a subgraph of the graph such that it is **possible** to reach_ `dest` _from both_ `src1` _and_ `src2` _via a set of edges of this subgraph_. In case such a subgraph does not exist, return `-1`.

A **subgraph** is a graph whose vertices and edges are subsets of the original graph. The **weight** of a subgraph is the sum of weights of its constituent edges.

**Example 1:**

![](./images/lc_2203_minimum_weighted_subgraph_with_the_required_paths_img1.png)
    
    
    **Input:** n = 6, edges = [[0,2,2],[0,5,6],[1,0,3],[1,4,5],[2,1,1],[2,3,3],[2,3,4],[3,4,2],[4,5,1]], src1 = 0, src2 = 1, dest = 5
    **Output:** 9
    **Explanation:**
    The above figure represents the input graph.
    The blue edges represent one of the subgraphs that yield the optimal answer.
    Note that the subgraph [[1,0,3],[0,5,6]] also yields the optimal answer. It is not possible to get a subgraph with less weight satisfying all the constraints.
    

**Example 2:**

![](./images/lc_2203_minimum_weighted_subgraph_with_the_required_paths_img2.png)
    
    
    **Input:** n = 3, edges = [[0,1,1],[2,1,1]], src1 = 0, src2 = 1, dest = 2
    **Output:** -1
    **Explanation:**
    The above figure represents the input graph.
    It can be seen that there does not exist any path from node 1 to node 2, hence there are no subgraphs satisfying all the constraints.
    

**Constraints:**

  * `3 <= n <= 10^5`
  * `0 <= edges.length <= 10^5`
  * `edges[i].length == 3`
  * `0 <= from_i, to_i, src1, src2, dest <= n - 1`
  * `from_i != to_i`
  * `src1`, `src2`, and `dest` are pairwise distinct.
  * `1 <= weight[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Easy to Understand & Dijkstra based approach — [`Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1.java`](./Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1.java)

```java
import java.util.*;

public class Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1 {
    class Pair {
        int node;
        long weight;

        Pair(int node, long weight) {
            this.node = node;
            this.weight = weight;
        }
    }

    public long minimumWeight(int n, int[][] edges, int src1, int src2, int dest) {
        List<List<Pair>> graph = new ArrayList<>();
        List<List<Pair>> revgraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
            revgraph.add(new ArrayList<>());
        }

        for (int edge[] : edges) {
            int src = edge[0];
            int desti = edge[1];
            int weight = edge[2];

            graph.get(src).add(new Pair(desti, weight));
            revgraph.get(desti).add(new Pair(src, weight));
        }

        long distanceFromsrc1[] = new long[n];
        long distanceFromsrc2[] = new long[n];
        long distanceFromDest[] = new long[n];

        Arrays.fill(distanceFromsrc1, Long.MAX_VALUE);
        Arrays.fill(distanceFromsrc2, Long.MAX_VALUE);
        Arrays.fill(distanceFromDest, Long.MAX_VALUE);

        dijkshtra(graph, src1, distanceFromsrc1);
        dijkshtra(graph, src2, distanceFromsrc2);
        dijkshtra(revgraph, dest, distanceFromDest);

        System.out.println(Arrays.toString(distanceFromsrc1));
        System.out.println(Arrays.toString(distanceFromsrc2));
        System.out.println(Arrays.toString(distanceFromDest));

        long ans = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if (distanceFromsrc1[i] != Long.MAX_VALUE && distanceFromsrc2[i] != Long.MAX_VALUE
                    && distanceFromDest[i] != Long.MAX_VALUE) {
                long temp = distanceFromsrc1[i] + distanceFromsrc2[i] + distanceFromDest[i];
                ans = Math.min(ans, temp);
            }
        }

        return ans == Long.MAX_VALUE ? -1 : ans;
    }

    public void dijkshtra(List<List<Pair>> graph, int src, long ans[]) {
        int n = graph.size();
        int visited[] = new int[n];

        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> {
            return Long.compare(a.weight, b.weight);
        });

        visited[src] = 1;
        pq.add(new Pair(src, 0));
        ans[src] = 0;

        while (pq.size() > 0) {
            Pair pair = pq.remove();

            if (ans[pair.node] < pair.weight) {
                continue;
            }

            for (Pair neigh : graph.get(pair.node)) {

                if (ans[neigh.node] > pair.weight + neigh.weight) {
                    ans[neigh.node] = pair.weight + neigh.weight;
                    pq.add(new Pair(neigh.node, pair.weight + neigh.weight));
                }
            }
        }
    }
}
```

### 💡 Approach 2: Minimum Weighted Subgraph With the Required Paths — [`Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach2.java`](./Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths/solutions/8455068/)_

```java
import java.util.*;

public class Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach2 {

    static class Edge {
        int to;
        int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static long[] dijkstra(int start, List<Edge>[] graph) {
        int n = graph.length;

        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq =
            new PriorityQueue<>(Comparator.comparingLong(a -> a[1]));

        dist[start] = 0;
        pq.offer(new long[]{start, 0});

        while (!pq.isEmpty()) {
            long[] curr = pq.poll();

            int node = (int) curr[0];
            long d = curr[1];

            if (d != dist[node]) {
                continue;
            }

            for (Edge e : graph[node]) {
                long newDist = d + e.weight;

                if (newDist < dist[e.to]) {
                    dist[e.to] = newDist;
                    pq.offer(new long[]{e.to, newDist});
                }
            }
        }

        return dist;
    }

    public long minimumWeight(
        int n,
        int[][] edges,
        int src1,
        int src2,
        int dest
    ) {

        List<Edge>[] graph = new ArrayList[n];
        List<Edge>[] reverseGraph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
            reverseGraph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            graph[u].add(new Edge(v, w));

            // Reverse edge: v -> u
            reverseGraph[v].add(new Edge(u, w));
        }

        // src1 -> every node
        long[] dist1 = dijkstra(src1, graph);

        // src2 -> every node
        long[] dist2 = dijkstra(src2, graph);

        // every node -> dest
        // Equivalent to dest -> every node in reversed graph
        long[] dist3 = dijkstra(dest, reverseGraph);

        long answer = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            if (dist1[i] == Long.MAX_VALUE ||
                dist2[i] == Long.MAX_VALUE ||
                dist3[i] == Long.MAX_VALUE) {
                continue;
            }

            long total = dist1[i] + dist2[i] + dist3[i];

            answer = Math.min(answer, total);
        }

        return answer == Long.MAX_VALUE ? -1 : answer;
    }
}
```

### 💡 Approach 3: Easy to understand solution  — [`Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach3.java`](./Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach3.java)

```java
import java.util.*;

public class Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach3 {
    public long minimumWeight(int n, int[][] edges, int src1, int src2, int dest) {

        List<int[]>[] graph = new ArrayList[n];
        List<int[]>[] reverse = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
            reverse[i] = new ArrayList<>();
        }

        for (int[] e : edges) {
            int u = e[0], v = e[1], w = e[2];
            graph[u].add(new int[]{v, w});
            reverse[v].add(new int[]{u, w}); // reverse edge
        }

        long[] dist1 = dijkstra(graph, src1, n);
        long[] dist2 = dijkstra(graph, src2, n);
        long[] dist3 = dijkstra(reverse, dest, n); // reverse graph

        long ans = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if (dist1[i] == Long.MAX_VALUE ||
                dist2[i] == Long.MAX_VALUE ||
                dist3[i] == Long.MAX_VALUE) continue;

            ans = Math.min(ans, dist1[i] + dist2[i] + dist3[i]);
        }

        return ans == Long.MAX_VALUE ? -1 : ans;
    }

    private long[] dijkstra(List<int[]>[] graph, int src, int n) {
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[src] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
        pq.offer(new long[]{src, 0});

        while (!pq.isEmpty()) {
            long[] curr = pq.poll();
            int node = (int) curr[0];
            long d = curr[1];

            if (d > dist[node]) continue;

            for (int[] nei : graph[node]) {
                int next = nei[0];
                long w = nei[1];

                if (dist[next] > d + w) {
                    dist[next] = d + w;
                    pq.offer(new long[]{next, dist[next]});
                }
            }
        }

        return dist;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2203_minimum_weighted_subgraph_with_the_required_paths/java/Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1Test.java)
- [`Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2203_minimum_weighted_subgraph_with_the_required_paths/java/Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach2Test.java)
- [`Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_2203_minimum_weighted_subgraph_with_the_required_paths/java/Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
