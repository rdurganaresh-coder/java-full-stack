<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #1857 — Largest Color Value in a Directed Graph

### *Graphs & Shortest Path · Hash Table, String, Dynamic Programming, Graph Theory, Topological Sort, Memoization, Counting, Directed Acyclic Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1857** | 🔴 Hard | Hash Table, String, Dynamic Programming, Graph Theory, Topological Sort, Memoization, Counting, Directed Acyclic Graph | [`Solution1857_LargestColorValueInADirectedGraph_Approach1.java`](./Solution1857_LargestColorValueInADirectedGraph_Approach1.java) · [`Solution1857_LargestColorValueInADirectedGraph_Approach2.java`](./Solution1857_LargestColorValueInADirectedGraph_Approach2.java) | [Open Problem](https://leetcode.com/problems/largest-color-value-in-a-directed-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a **directed graph** of `n` colored nodes and `m` edges. The nodes are numbered from `0` to `n - 1`.

You are given a string `colors` where `colors[i]` is a lowercase English letter representing the **color** of the `i^th` node in this graph (**0-indexed**). You are also given a 2D array `edges` where `edges[j] = [a_j, b_j]` indicates that there is a **directed edge** from node `a_j` to node `b_j`.

A valid **path** in the graph is a sequence of nodes `x_1 -> x_2 -> x_3 -> ... -> x_k` such that there is a directed edge from `x_i` to `x_i+1` for every `1 <= i < k`. The **color value** of the path is the number of nodes that are colored the **most frequently** occurring color along that path.

Return _the**largest color value** of any valid path in the given graph, or _`-1` _if the graph contains a cycle_.

**Example 1:**

![](./images/lc_1857_largest_color_value_in_a_directed_graph_img1.png)
    
    
    **Input:** colors = "abaca", edges = [[0,1],[0,2],[2,3],[3,4]]
    **Output:** 3
    **Explanation:** The path 0 -> 2 -> 3 -> 4 contains 3 nodes that are colored "a" (red in the above image).
    

**Example 2:**

![](./images/lc_1857_largest_color_value_in_a_directed_graph_img2.png)
    
    
    **Input:** colors = "a", edges = [[0,0]]
    **Output:** -1
    **Explanation:** There is a cycle from 0 to 0.
    

**Constraints:**

  * `n == colors.length`
  * `m == edges.length`
  * `1 <= n <= 10^5`
  * `0 <= m <= 10^5`
  * `colors` consists of lowercase English letters.
  * `0 <= a_j, b_j < n`

---

## ☕ Java Solutions

### 💡 Approach 1: Using DFS [C++/Python/Java] — [`Solution1857_LargestColorValueInADirectedGraph_Approach1.java`](./Solution1857_LargestColorValueInADirectedGraph_Approach1.java)

#### 📝 Explanation

**🚀 Using DFS**

- We do a DFS from each node to track the **maximum count of each color** in all paths that are **starting there** (at each node).
- We use a 2 state check where
    - `vis[node] = 0` **:** means **not visited**.
    - `vis[node] = 1` **:** means **visiting**
    - `vis[node] = 2` **:** means **visited**.
- This is used to detect cycles as we can track nodes that we have visited earlier using this (revisiting visited nodes indicates cycles).
- So in the DFS when we meet a node that we've visited earlier we simply return `INT_MAX` which means that there's a cycle present.
- For each neighbour `next` of the current node we DFS(`next`) and propogate it when we find a cycle.
- Otherwise, for each color we compute

- At the end we mark the node as visited and return the best count possible starting from this node onwards.
---
**💻 DFS Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/largest-color-value-in-a-directed-graph/solutions/6781399/)_

```java
import java.util.*;

public class Solution1857_LargestColorValueInADirectedGraph_Approach1 {
    private static final int INF = Integer.MAX_VALUE;
    public int largestPathValue(String colors, int[][] edges) {
        int n = colors.length();
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());
        for (int[] e : edges)
            adj.get(e[0]).add(e[1]);
            
        int[][] count = new int[n][26];
        int[] vis = new int[n];
        int ans = 0;

        for (int i = 0; i < n && ans != INF; i++) {
            ans = Math.max(ans, dfs(i, colors, adj, count, vis));
        }
        return ans == INF ? -1 : ans;
    }

    private int dfs(int node, String colors,List<List<Integer>> adj,int[][] count,int[] vis) {
        if (vis[node] == 1)
            return INF;
        if (vis[node] == 2) {
            return count[node][colors.charAt(node) - 'a'];
        }

        vis[node] = 1;
        for (int nxt : adj.get(node)) {
            int res = dfs(nxt, colors, adj, count, vis);
            if (res == INF)
                return INF;
            for (int c = 0; c < 26; c++) {
                count[node][c] = Math.max(count[node][c], count[nxt][c]);
            }
        }
        int col = colors.charAt(node) - 'a';
        count[node][col]++;
        vis[node] = 2;

        return count[node][col];
    }
}
```

### 💡 Approach 2: 🔥SIMPLE💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution1857_LargestColorValueInADirectedGraph_Approach2.java`](./Solution1857_LargestColorValueInADirectedGraph_Approach2.java)

#### 📝 Explanation

---

**🧠 Intuition**

We are given a **directed graph** where each node is assigned a color. We need to find the maximum number of occurrences of a single color along **any valid path** in the graph. If the graph has a **cycle**, return `-1`.

This problem can be modeled as a **topological sort** + **dynamic programming on DAGs**.

---

**⚙️ Approach**

1. **Graph Construction**:

   * Build an adjacency list `adj` to represent the graph.
   * Track the in-degrees of each node using an array `indegree`.

2. **Color Count DP Table**:

   * Define a DP table `dp[node][color]` where `color` ranges from `0` to `25` (a–z).
     `dp[node][c]` stores the **maximum count of color `c`** along any path ending at `node`.

3. **Topological Sort using Kahn’s Algorithm**:

   * Initialize a queue with nodes of in-degree `0`.
   * Traverse the graph:

     * For each neighbor, update its color counts based on the current node.
     * When a neighbor's in-degree becomes 0, push it into the queue.

4. **Cycle Detection**:

   * Count visited nodes. If it’s less than `n`, the graph contains a cycle, and we return `-1`.

---

**⏱ Complexity**

* **Time complexity:** $O(n + e + 26 \cdot e) = O(n + 26e) = O(n + e)$

  * `n` for node initialization
  * `e` for edges
  * `26e` for color updates (26 is constant)

* **Space complexity:** $O(n + e + 26n) = O(n + e)$

  * `O(n + e)` for the graph
  * `O(26n)` for the DP table

---

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/largest-color-value-in-a-directed-graph/solutions/6781977/)_

```java
java []
import java.util.*;

public class Solution1857_LargestColorValueInADirectedGraph_Approach2 {
    public int largestPathValue(String colors, int[][] edges) {
        int n = colors.length();
        List<List<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[n];

        // Initialize adjacency list
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build graph and indegree array
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            indegree[v]++;
        }

        // dp[node][color] where color is from 0 to 25 for 'a' to 'z'
        int[][] dp = new int[n][26];
        Queue<Integer> queue = new ArrayDeque<>();

        // Initialize nodes with indegree 0
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
            int colorIdx = colors.charAt(i) - 'a';
            dp[i][colorIdx] = 1;
        }

        int visited = 0;
        int maxColorValue = 0;

        while (!queue.isEmpty()) {
            int node = queue.poll();
            visited++;

            for (int neighbor : adj.get(node)) {
                for (int c = 0; c < 26; c++) {
                    int increment = (colors.charAt(neighbor) - 'a' == c) ? 1 : 0;
                    dp[neighbor][c] = Math.max(dp[neighbor][c], dp[node][c] + increment);
                }

                indegree[neighbor]--;
                if (indegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }

            for (int val : dp[node]) {
                maxColorValue = Math.max(maxColorValue, val);
            }
        }

        // If not all nodes were visited, a cycle exists
        return visited == n ? maxColorValue : -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1857_LargestColorValueInADirectedGraph_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_1857_largest_color_value_in_a_directed_graph/java/Solution1857_LargestColorValueInADirectedGraph_Approach1Test.java)
- [`Solution1857_LargestColorValueInADirectedGraph_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_1857_largest_color_value_in_a_directed_graph/java/Solution1857_LargestColorValueInADirectedGraph_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
