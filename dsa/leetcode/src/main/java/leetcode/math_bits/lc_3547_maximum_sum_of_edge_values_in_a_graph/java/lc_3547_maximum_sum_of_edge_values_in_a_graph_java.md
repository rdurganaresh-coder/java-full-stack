<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3547 — Maximum Sum of Edge Values in a Graph

### *Bit Manipulation & Math · Math, Greedy, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3547** | 🔴 Hard | Math, Greedy, Graph Theory | [`Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach1.java`](./Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach1.java) · [`Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2.java`](./Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2.java) · [`Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach3.java`](./Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-sum-of-edge-values-in-a-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an **undirected connected** graph of `n` nodes, numbered from `0` to `n - 1`. Each node is connected to **at most** 2 other nodes.

The graph consists of `m` edges, represented by a 2D array `edges`, where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i`.

You have to assign a **unique** value from `1` to `n` to each node. The value of an edge will be the **product** of the values assigned to the two nodes it connects.

Your score is the sum of the values of all edges in the graph.

Return the **maximum** score you can achieve.

**Example 1:**

![](./images/lc_3547_maximum_sum_of_edge_values_in_a_graph_img1.png)

**Input:** n = 4, edges = [[0,1],[1,2],[2,3]]

**Output:** 23

**Explanation:**

The diagram above illustrates an optimal assignment of values to nodes. The sum of the values of the edges is: `(1 * 3) + (3 * 4) + (4 * 2) = 23`.

**Example 2:**

![](./images/lc_3547_maximum_sum_of_edge_values_in_a_graph_img2.png)

**Input:** n = 6, edges = [[0,3],[4,5],[2,0],[1,3],[2,4],[1,5]]

**Output:** 82

**Explanation:**

The diagram above illustrates an optimal assignment of values to nodes. The sum of the values of the edges is: `(1 * 2) + (2 * 4) + (4 * 6) + (6 * 5) + (5 * 3) + (3 * 1) = 82`.

**Constraints:**

  * `1 <= n <= 5 * 10^4`
  * `m == edges.length`
  * `1 <= m <= n`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * There are no repeated edges.
  * The graph is connected.
  * Each node is connected to at most 2 other nodes.

---

## ☕ Java Solutions

### 💡 Approach 1: O(1) approach since they nerfed the problem (1ms, Beats 100%) — [`Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach1.java`](./Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Due to the errors with the original problem statement, and concerns that it might just be unsolvable with the given constraints, the problem writers changed the statement to only allow connected graphs.

Since each node is connected to at most two other nodes, this means the whole graph is a single cycle (if edges.length == $$n$$) or a single line (if edges.length == $$n - 1$$). We can compute the new product summation using $$O(1)$$ math.

**Approach**

<!-- Describe your approach to solving the problem. -->
This approach uses $$O(1)$$ extra time and creates $$O(1)$$ extra space.
The correct cycle/line arrangement remains the same as the original intended solution.

Something like
$$1 - 3 - 5 - 7 - 6 - 4 - 2$$
for a line of $$n = 7$$

This arrangement starts with $$n$$ and places the next largest unused number right next to the largest number that isnt fully surrounded, greedily maximizing the total sum.

Making the full summation
$$1*3$$ + $$3*5$$ + $$5*7$$ + $$7*6$$ + $$6*4$$ + $$4*2$$

Essentially a summation of the products of adjacent numbers with the same parity, along with $$n * (n - 1)$$ from the center two numbers with different parity.

If the graph is a cycle it also adds $$1*2 = 2$$ to the product from the ends of the line segment connecting together.

Discounting the $$n * (n - 1)$$ and the $$1*2$$ terms we have
$$1*3$$ + $$3*5$$ + $$5*7$$
and $$6*4$$ + $$4*2$$

The number of odd products, lets call this number $$x$$ will be one less than the number of odd numbers less than or equal to $$n$$.
This can be expressed as $$floor(\frac{n - 1}{2})$$

The number of even products $$y$$ will be one less than the number of even numbers less than or equal to $$n$$.
This can be expressed as $$floor(\frac{n}{2}) - 1$$

You can find these expressions yourself by making a table of values.

The $$k$$th odd number is $$2k - 1$$ and the $$k$$th even number is $$2k$$

Thus the odd product summation can be expressed as

$$\sum_{k=1}^{x}(2k - 1)*(2(k +1)-1) = \sum_{k=1}^{x}(4k^2-1)$$

($$2(k+1)-1$$ points to the next or $$k+1$$th odd number)

While the even product summation is

$$\sum_{k=1}^{y}(2k)*(2(k+1)) = 4\sum_{k=1}^{y}(k^2+k)$$

By breaking these terms up and using the known summation formulas
$$\sum_{k=1}^nk=\frac{n(n+1)}{2}$$ and $$\sum_{k=1}^nk^2=\frac{n(n+1)(2n+1)}{6}$$

We can simplify the odd summation to $$\frac{2}{3}*x(x+1)(2x+1)-x$$
and the even summation to $$\frac{4}{3}*y(y+1)(y+2)$$

We add the $$n(n-1)$$ term always and the $$1*2=2$$ term only if the graph is a cycle (edges.length == n).
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(1)$$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-edge-values-in-a-graph/solutions/6748053/)_

```java
import java.util.*;

public class Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach1 {
    public long maxScore(int n, int[][] edges) {
        long x = (n - 1) / 2;
        long y = n / 2 - 1;

        long oddSum = x * (x + 1) * (2 * x + 1) / 3 * 2 - x;
        long evenSum = y * (y + 1) * (y + 2) / 3 * 4;

        long ans = oddSum + evenSum + n * (n - 1L);
        if (edges.length == n) {
            ans += 2;
        }

        return ans;
    }
}
```

### 💡 Approach 2: [NEW][Python] Math, O(1) — [`Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2.java`](./Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2.java)

#### 📝 Explanation

[NEW][Python] Math, O(1)
----------------------------------------------

**Graph Intuition**

Each node is connected to at most 2 other nodes,
o the graph is a path or a cycle.

If there is a cycle,
then the number of edges is `n`,
otherwise `n - 1`.

**Math Intuition**

The maximum edge sum occurs
when large values are placed at adjacent nodes,
ideally in the middle of a path/cycle.

**Solution 1**

The path will be like `1 3 5 7 9 ... 10 8 6 4 2`,
with `n * (n - 1)` in the middle.

If the graph has a cycle `len(edges) == n`,
`1 * 2` can contribute 2 extra points.

Time `O(n)`
Space `O(1)`

**Solution 2**

This is an algebraic simplification of the summation in the first method.

The `+2` again adds the small bonus when there's a cycle.

Time `O(1)`
Space `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-edge-values-in-a-graph/solutions/6772352/)_

```java
import java.util.*;

public class Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2 {
    public long maxScore(int n, int[][] edges) {
            long res = 1L * (n - 1) * n * (n + n - 1) / 6 +  1L * (n - 1) * (n - 1);
            return edges.length == n ? res + 2 : res;
        }
}
```

### 💡 Approach 3: Greedy value assignment on paths to maximize edge sum in an undirected graph by coderkb — [`Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach3.java`](./Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach3.java)

#### 📝 Explanation

**Intuition**

We want to assign unique values $1 \ldots n$ to each node so that the sum of the product of values on connected edges is maximized. To do this, we assign larger values to more "connected" or central nodes (like cycle centers or path midpoints), as these values will appear in more products.

---

**Approach**

1. **Build Graph and Degree Count:**

   * Create adjacency list and compute degree of each node.

2. **Assign Values to Degree 0 Nodes (Isolated):**

   * They don’t contribute to any edge; assign them smallest unused values.

3. **Handle Trees (Paths with Degree 1):**

   * Use BFS to find linear paths starting at degree 1 nodes.
   * Sort these paths by size.
   * Assign smaller values to the ends, larger values in the center (greedy approach to maximize edge sum).

4. **Handle Cycles (All Nodes with Degree 2):**

   * Use BFS to detect unvisited cycles.
   * Assign increasing values directly to all nodes in the cycle.

5. **Compute Final Answer:**

   * For each edge, compute product of its endpoint values and add to the total sum.

---

**Complexity**

* **Time Complexity:** $O(n + m + n \log n)$
  (Graph traversal + sorting paths)
* **Space Complexity:** $O(n + m)$
  (Graph, visited array, values, and paths)

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-edge-values-in-a-graph/solutions/6732963/)_

```java
import java.util.*;

public class Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach3 {
    // Helper to find connected path from a node using BFS
    private void findPath(List<List<Integer>> graph, int src, boolean[] visited, List<Integer> path) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(src);
        visited[src] = true;

        while (!queue.isEmpty()) {
            int top = queue.poll();
            path.add(top);
            for (int next : graph.get(top)) {
                if (!visited[next]) {
                    visited[next] = true;
                    queue.add(next);
                }
            }
        }
    }

    public long maxScore(int n, int[][] edges) {
        // Build graph and degree map
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; ++i) graph.add(new ArrayList<>());
        int[] degree = new int[n];
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
            degree[edge[0]]++;
            degree[edge[1]]++;
        }

        int[] values = new int[n];
        Arrays.fill(values, -1);
        boolean[] visited = new boolean[n];
        int valueToAssign = 1;

        // Step 1: Handle isolated nodes
        for (int i = 0; i < n; ++i) {
            if (degree[i] == 0) values[i] = valueToAssign++;
        }

        // Step 2: Handle path-like components (trees)
        List<List<Integer>> normalPaths = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            if (degree[i] == 1 && !visited[i]) {
                path.clear();
                findPath(graph, i, visited, path);
                normalPaths.add(new ArrayList<>(path));
            }
        }

        // Sort by size to assign bigger values to longer paths
        normalPaths.sort(Comparator.comparingInt(List::size));
        for (List<Integer> normalPath : normalPaths) {
            int size = normalPath.size();
            int low = 0, high = size - 1;
            while (low <= high) {
                values[normalPath.get(low)] = valueToAssign++;
                if (low != high) values[normalPath.get(high)] = valueToAssign++;
                ++low;
                --high;
            }
        }

        // Step 3: Handle cyclic paths
        List<List<Integer>> cyclicPaths = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            if (degree[i] == 2 && !visited[i]) {
                path.clear();
                findPath(graph, i, visited, path);
                cyclicPaths.add(new ArrayList<>(path));
            }
        }

        for (List<Integer> cyclePath : cyclicPaths) {
            for (int node : cyclePath) {
                values[node] = valueToAssign++;
            }
        }

        // Step 4: Compute final score
        long ans = 0;
        for (int[] edge : edges) {
            ans += (long) values[edge[0]] * values[edge[1]];
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3547_maximum_sum_of_edge_values_in_a_graph/java/Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach1Test.java)
- [`Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3547_maximum_sum_of_edge_values_in_a_graph/java/Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach2Test.java)
- [`Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3547_maximum_sum_of_edge_values_in_a_graph/java/Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
