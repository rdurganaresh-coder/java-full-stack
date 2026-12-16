<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2858 — Minimum Edge Reversals So Every Node Is Reachable

### *Dynamic Programming · Dynamic Programming, Depth-First Search, Breadth-First Search, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2858** | 🔴 Hard | Dynamic Programming, Depth-First Search, Breadth-First Search, Graph Theory | [`Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach1.java`](./Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach1.java) · [`Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach2.java`](./Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach2.java) · [`Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach3.java`](./Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-edge-reversals-so-every-node-is-reachable/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a **simple directed graph** with `n` nodes labeled from `0` to `n - 1`. The graph would form a **tree** if its edges were bi-directional.

You are given an integer `n` and a **2D** integer array `edges`, where `edges[i] = [u_i, v_i]` represents a **directed edge** going from node `u_i` to node `v_i`.

An **edge reversal** changes the direction of an edge, i.e., a directed edge going from node `u_i` to node `v_i` becomes a directed edge going from node `v_i` to node `u_i`.

For every node `i` in the range `[0, n - 1]`, your task is to **independently** calculate the **minimum** number of **edge reversals** required so it is possible to reach any other node starting from node `i` through a **sequence** of **directed edges**.

Return _an integer array_`answer` _, where_`answer[i]`_is the_ __ _**minimum** number of **edge reversals** required so it is possible to reach any other node starting from node _`i` _through a**sequence** of **directed edges**._

**Example 1:**

![](./images/lc_2858_minimum_edge_reversals_so_every_node_is_reachable_img1.png)
    
    
    **Input:** n = 4, edges = [[2,0],[2,1],[1,3]]
    **Output:** [1,1,0,2]
    **Explanation:** The image above shows the graph formed by the edges.
    For node 0: after reversing the edge [2,0], it is possible to reach any other node starting from node 0.
    So, answer[0] = 1.
    For node 1: after reversing the edge [2,1], it is possible to reach any other node starting from node 1.
    So, answer[1] = 1.
    For node 2: it is already possible to reach any other node starting from node 2.
    So, answer[2] = 0.
    For node 3: after reversing the edges [1,3] and [2,1], it is possible to reach any other node starting from node 3.
    So, answer[3] = 2.
    

**Example 2:**

![](./images/lc_2858_minimum_edge_reversals_so_every_node_is_reachable_img2.png)
    
    
    **Input:** n = 3, edges = [[1,2],[2,0]]
    **Output:** [2,0,1]
    **Explanation:** The image above shows the graph formed by the edges.
    For node 0: after reversing the edges [2,0] and [1,2], it is possible to reach any other node starting from node 0.
    So, answer[0] = 2.
    For node 1: it is already possible to reach any other node starting from node 1.
    So, answer[1] = 0.
    For node 2: after reversing the edge [1, 2], it is possible to reach any other node starting from node 2.
    So, answer[2] = 1.
    

**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= u_i == edges[i][0] < n`
  * `0 <= v_i == edges[i][1] < n`
  * `u_i != v_i`
  * The input is generated such that if the edges were bi-directional, the graph would be a tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Re-rooting O(n) (share this thought process in the interview to nail it) — [`Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach1.java`](./Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
For each starting node, do a traversal and count reversals needed. This would work but it's O(n²) time since it takes O(n) time for each of the n starting nodes.

To optimize it, the intuition is to avoid the recomputation, which means  either
- Memorize the intermedium results (divide and conquer mindset) or
- Develop the results from the previous results (coming up with a transfer function `f(i + 1) = g(f(i))`.

Since I am solving the same tree structure n times, just with different roots. There must be a relationship between solutions for adjacent nodes. If I know the answer for node A, and B is adjacent to A, what changes when I make B the root instead?

When I change the root from A to B, the entire tree structure stays the same except for one edge - the edge between A and B flips its direction. So if I know `result[A]`, I can compute `result[B]` by just considering how that one edge changes:
- If I was using A→B (cost 0), now I need B→A (cost 1): change = +1
- If I was using B→A (cost 1), now I need A→B (cost 0): change = -1

**Approach**

<!-- Describe your approach to solving the problem. -->
This gives me a two-step algorithm:
- Pick any root (say node 0) and compute its result using DFS - $$O(n)$$
- Use DFS again to propagate results to all other nodes using the relationship - $$O(n)$$

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-edge-reversals-so-every-node-is-reachable/solutions/7094162/)_

```java
import java.util.*;

public class Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach1 {
    // Naive approach - O(n^2) time
    public int[] minEdgeReversals(int n, int[][] edges) {
        int[] result = new int[n];
        
        for (int start = 0; start < n; start++) {
            result[start] = countReversalsNeeded(start, n, edges);
        }
        return result;
    }
    
    private int countReversalsNeeded(int start, int n, int[][] edges) {
        // Build graph and do BFS/DFS from start
        // Count how many edges need to be reversed
        // This is O(n) per start node
    }
}
```

### 💡 Approach 2: [Java] Rerooting Technique (2 DFS)  with explanation - O(n) — [`Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach2.java`](./Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach2.java)

#### 📝 Explanation

**Intuition**

Treat each edge as:
	•	original direction u -> v with cost 0
	•	reverse direction v -> u with cost 1

First compute the number of reversals needed when root is 0.
Then reroot the tree:
	•	moving root across an original edge → +1
	•	moving across a reversed edge → -1

**Approach**

1.	Build adjacency list storing {neighbor, weight}
2.	Run DFS to compute cost[0]
3.	Run another DFS to reroot and compute cost for all nodes

**Complexity**

- Time complexity: O(n)

- Space complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/minimum-edge-reversals-so-every-node-is-reachable/solutions/7654720/)_

```java
import java.util.*;

public class Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach2 {
    public int[] minEdgeReversals(int n, int[][] edges) {
        
        List<int[]>[] adjList = new ArrayList[n];
        int[] cost = new int[n];

        for(int i = 0; i < n; i++) {
            adjList[i] = new ArrayList<>();
        }

        for(int[] edge : edges) {
            adjList[edge[0]].add(new int[]{edge[1], 0}); //original edge: u -> v = 0
            adjList[edge[1]].add(new int[]{edge[0], 1}); //Reversed edge: v -> u = 1
        }

        dfsRoot0(0, -1, adjList, cost); //find cost[0]
        dfsRoots(0, -1, adjList, cost); //Reroot nodes using cost[0] as basline

        return cost;
    }

    private void dfsRoot0(int node, int parent, List<int[]>[] adjList, int[] cost) {
        for(int[] next : adjList[node]) {
            int nei = next[0];
            int weight = next[1];

            if(nei == parent) continue;

            cost[0] += weight;
            dfsRoot0(nei, node, adjList, cost);
        }
    }

    private void dfsRoots(int node, int parent, List<int[]>[] adjList, int[] cost) {
        for(int[] next : adjList[node]) {
            int nei = next[0];
            int weight = next[1];

            if(nei == parent) {
                continue;
            }

            int value = weight == 0 ? 1 : -1;
            cost[nei] = cost[node] + value;
            dfsRoots(nei, node, adjList, cost);
        }
    }
}
```

### 💡 Approach 3: 🌳 One DFS to Rule Them All: Rerooting for Min Edge Reversals — [`Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach3.java`](./Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach3.java)

#### 📝 Explanation

**Minimum Edge Reversals So Every Node Is Reachable**

**Intuition**

Treat the directed graph as **undirected**, but tag each edge with its real direction. If I already know the answer for node `0`, I can get the answer for every other node by **rerooting** — I don't need to run a fresh DFS from each node.

Key insight: moving the root from a node to its neighbor only flips the cost of **one** edge — the edge between them. Everything else stays the same.

**Approach**

Store each edge twice, with a sign for direction:
- `u -> v` real edge stored as `{v, 1}` on `u`
- reverse view stored as `{u, -1}` on `v`

**Pass 1 — base DFS from 0:**
Count reversals needed to reach every node starting from `0`. An edge I traverse against its real direction (`-1`) costs one reversal.

**Pass 2 — reroot DFS:**
Push the answer outward from `0`. When moving root `node -> child`, only their shared edge changes:
- edge was `node -> child` (real): free from `node`, must reverse from `child` → `ans[child] = ans[node] + 1`
- edge was `child -> node` (real): reversed from `node`, free from `child` → `ans[child] = ans[node] - 1`

**Complexity**

- **Time:** `O(n)` — two DFS passes over a tree (`n-1` edges)
- **Space:** `O(n)` — graph + recursion stack

_Explanation source: [original post](https://leetcode.com/problems/minimum-edge-reversals-so-every-node-is-reachable/solutions/8374585/)_

```java
import java.util.*;

public class Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach3 {
    public int[] minEdgeReversals(int n, int[][] edges) {
        int[] ans = new int[n];
        List<int[]>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        // store every edge both ways: real direction = 1, reversed view = -1
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            graph[u].add(new int[] {v, 1});
            graph[v].add(new int[] {u, -1});
        }

        // pass 1: reversals to reach all nodes from 0
        ans[0] = dfs(graph, 0, new boolean[n]);

        // pass 2: reroot from 0 to every node
        // moving root node -> child flips only the edge between them:
        //   edge was node->child : ans[child] = ans[node] + 1
        //   edge was child->node : ans[child] = ans[node] - 1
        dpDfs(graph, 0, new boolean[n], ans);
        return ans;
    }

    private int dfs(List<int[]>[] graph, int node, boolean[] visited) {
        visited[node] = true;
        int reversals = 0;
        for (int[] child : graph[node]) {
            if (!visited[child[0]]) {
                if (child[1] == -1) reversals++; // walking against real direction
                reversals += dfs(graph, child[0], visited);
            }
        }
        return reversals;
    }

    private void dpDfs(List<int[]>[] graph, int node, boolean[] visited, int[] ans) {
        visited[node] = true;
        for (int[] child : graph[node]) {
            if (visited[child[0]]) continue; // parent, already set

            ans[child[0]] = child[1] == -1 ? ans[node] - 1 : ans[node] + 1;
            dpDfs(graph, child[0], visited, ans);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2858_minimum_edge_reversals_so_every_node_is_reachable/java/Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach1Test.java)
- [`Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2858_minimum_edge_reversals_so_every_node_is_reachable/java/Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach2Test.java)
- [`Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2858_minimum_edge_reversals_so_every_node_is_reachable/java/Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
