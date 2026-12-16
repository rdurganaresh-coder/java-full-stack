<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3558 — Number of Ways to Assign Edge Weights I

### *Trees & Tries · Math, Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3558** | 🟡 Medium | Math, Tree, Depth-First Search | [`Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1.java`](./Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1.java) · [`Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach2.java`](./Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach2.java) · [`Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach3.java`](./Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an undirected tree with `n` nodes labeled from 1 to `n`, rooted at node 1. The tree is represented by a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i]` indicates that there is an edge between nodes `u_i` and `v_i`.

Initially, all edges have a weight of 0. You must assign each edge a weight of either **1** or **2**.

The **cost** of a path between any two nodes `u` and `v` is the total weight of all edges in the path connecting them.

Select any one node `x` at the **maximum** depth. Return the number of ways to assign edge weights in the path from node 1 to `x` such that its total cost is **odd**.

Since the answer may be large, return it **modulo** `10^9 + 7`.

**Note:** Ignore all edges **not** in the path from node 1 to `x`.

**Example 1:**

![](./images/lc_3558_number_of_ways_to_assign_edge_weights_i_img1.png)

**Input:** edges = [[1,2]]

**Output:** 1

**Explanation:**

  * The path from Node 1 to Node 2 consists of one edge (`1 → 2`).
  * Assigning weight 1 makes the cost odd, while 2 makes it even. Thus, the number of valid assignments is 1.



**Example 2:**

![](./images/lc_3558_number_of_ways_to_assign_edge_weights_i_img2.png)

**Input:** edges = [[1,2],[1,3],[3,4],[3,5]]

**Output:** 2

**Explanation:**

  * The maximum depth is 2, with nodes 4 and 5 at the same depth. Either node can be selected for processing.
  * For example, the path from Node 1 to Node 4 consists of two edges (`1 → 3` and `3 → 4`).
  * Assigning weights (1,2) or (2,1) results in an odd cost. Thus, the number of valid assignments is 2.



**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i] == [u_i, v_i]`
  * `1 <= u_i, v_i <= n`
  * `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1.java`](./Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1.java)

```java
import java.util.*;

public class Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1 {

    private static final int MOD = 1_000_000_007;

    private int qpow(int x, int y) {
        long res = 1;
        long base = x;
        while (y > 0) {
            if ((y & 1) == 1) {
                res = (res * base) % MOD;
            }
            base = (base * base) % MOD;
            y >>= 1;
        }
        return (int) res;
    }

    private int dfs(List<List<Integer>> g, int x, int f) {
        int maxDep = 0;
        for (int y : g.get(x)) {
            if (y == f) continue;
            maxDep = Math.max(maxDep, dfs(g, y, x) + 1);
        }
        return maxDep;
    }

    public int assignEdgeWeights(int[][] edges) {
        int n = edges.length + 1;
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            g.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            g.get(u).add(v);
            g.get(v).add(u);
        }
        int maxDep = dfs(g, 1, 0);
        return qpow(2, maxDep - 1);
    }
}
```

### 💡 Approach 2: Number of Ways to Assign Edge Weights I | DFS Math | Beats 100% — [`Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach2.java`](./Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach2.java)

#### 📝 Explanation

**Intuition: The Parity Rule**

The objective is to assign weights of $1$ or $2$ to the edges of a path such that the total sum of the path is an odd number.

Adding $2$ to an integer does not change its parity. Therefore, edges assigned a weight of $2$ do not affect the final constraint.

To ensure the final sum is odd, we must select an odd number of edges to be assigned a weight of $1$.

---

Let the maximum depth from node $1$ be $k$, so the chosen root-to-deepest path contains $k$ edges.

Each edge can be assigned:

* $1$ (odd), $2$ (even)

The path cost is odd iff an odd number of edges receive weight $1$.

Among all $2^k$ assignments, exactly half have odd parity and half have even parity. Therefore, the number of valid assignments is:

$$
\begin{aligned}
\frac{2^k}{2}=2^{k-1}
\end{aligned}
$$

So the problem reduces to finding the maximum depth of the tree.

---

<div align = center >

</div>

**Complexity Analysis**

* **Time Complexity:** $O(n)$ — Depth-first search traverses each node exactly once, dominating the $O(\log n)$ fast exponentiation step.
* **Space Complexity:** $O(n)$ — Adjacency list and worst-case recursion stack size match the number of nodes.

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-i/solutions/8326725/)_

```java
import java.util.*;

public class Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach2 {
    private static final int mod = 1_000_000_007;

    public int assignEdgeWeights(int[][] edges) {
        int n = edges.length + 1;
        List<Integer>[] graph = new ArrayList[n + 1];
        Arrays.setAll(graph, i -> new ArrayList<>());
        
        for (int[] e : edges) {
            graph[e[0]].add(e[1]);
            graph[e[1]].add(e[0]);
        }

        return (int) pow(2, dfs(1, 0, graph) - 1);
    }

    private int dfs(int node, int prev, List<Integer>[] graph) {
        int dist = 0;
        for (int g : graph[node])
            if (g != prev)
                dist = Math.max(dist, dfs(g, node, graph) + 1);
        return dist;
    }

    private long pow(long base, int exp) {
        long res = 1;
        while (exp > 0) {
            if (exp % 2 > 0)
                res = res * base % mod;
            base = base * base % mod;
            exp /= 2;
        }
        return res;
    }
}
```

### 💡 Approach 3: Easy Solution and explanation || Maths with images — [`Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach3.java`](./Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach3.java)

#### 📝 Explanation

**Intuition**

The answer depends on the maximum depth of the tree when rooted at node `1`. After finding this depth, the number of valid edge-weight assignments is `2^(depth - 1)`. Therefore, we first compute the height of the tree and then use fast exponentiation to calculate the result modulo `1e9 + 7`.

**Approach**

1. Build an undirected adjacency list from the given edges.
2. Perform a DFS starting from node `1`:
   - Keep track of the parent node to avoid revisiting it.
   - For each child, recursively compute its depth.
   - Return the maximum depth among all children.
3. Let the maximum depth from node `1` be `depth`.
4. Compute `2^(depth - 1) mod (1e9 + 7)` using Binary Exponentiation.

**Complexity**

- Time complexity: **O(N)**
  - Building the adjacency list takes `O(N)`.
  - DFS visits every node exactly once.
  - Binary exponentiation takes `O(log N)`.

- Space complexity: **O(N)**
  - Adjacency list requires `O(N)` space.
  - DFS recursion stack can take up to `O(N)` space in the worst case.

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-i/solutions/8327094/)_

```java
import java.util.*;

public class Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach3 {
    private static final int MOD = 1_000_000_007;

    private int power(long a, long b) {
        long ans = 1;
        a %= MOD;

        while (b > 0) {
            if ((b & 1) == 1) {
                ans = (ans * a) % MOD;
            }

            a = (a * a) % MOD;
            b >>= 1;
        }

        return (int) ans;
    }

    private int dfs(int node, int parent, List<List<Integer>> adj) {
        int ans = 0;

        for (int child : adj.get(node)) {
            if (child != parent) {
                ans = Math.max(ans, 1 + dfs(child, node, adj));
            }
        }

        return ans;
    }

    public int assignEdgeWeights(int[][] edges) {
        int n = edges.length + 2;

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int depth = dfs(1, -1, adj);

        return power(2, depth - 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3558_number_of_ways_to_assign_edge_weights_i/java/Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1Test.java)
- [`Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3558_number_of_ways_to_assign_edge_weights_i/java/Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach2Test.java)
- [`Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3558_number_of_ways_to_assign_edge_weights_i/java/Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
