<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2508 — Add Edges to Make Degrees of All Nodes Even

### *Arrays, Hashing & Greedy · Hash Table, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2508** | 🔴 Hard | Hash Table, Graph Theory | [`Solution2508_AddEdgesToMakeDegreesOfAllNodesEven.java`](./Solution2508_AddEdgesToMakeDegreesOfAllNodesEven.java) | [Open Problem](https://leetcode.com/problems/add-edges-to-make-degrees-of-all-nodes-even/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an **undirected** graph consisting of `n` nodes numbered from `1` to `n`. You are given the integer `n` and a **2D** array `edges` where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i`. The graph can be disconnected.

You can add **at most** two additional edges (possibly none) to this graph so that there are no repeated edges and no self-loops.

Return `true` _if it is possible to make the degree of each node in the graph even, otherwise return_`false` _._

The degree of a node is the number of edges connected to it.

**Example 1:**

![](./images/lc_2508_add_edges_to_make_degrees_of_all_nodes_even_img1.png)
    
    
    **Input:** n = 5, edges = [[1,2],[2,3],[3,4],[4,2],[1,4],[2,5]]
    **Output:** true
    **Explanation:** The above diagram shows a valid way of adding an edge.
    Every node in the resulting graph is connected to an even number of edges.
    

**Example 2:**

![](./images/lc_2508_add_edges_to_make_degrees_of_all_nodes_even_img2.png)
    
    
    **Input:** n = 4, edges = [[1,2],[3,4]]
    **Output:** true
    **Explanation:** The above diagram shows a valid way of adding two edges.

**Example 3:**

![](./images/lc_2508_add_edges_to_make_degrees_of_all_nodes_even_img3.png)
    
    
    **Input:** n = 4, edges = [[1,2],[1,3],[1,4]]
    **Output:** false
    **Explanation:** It is not possible to obtain a valid graph with adding at most 2 edges.

**Constraints:**

  * `3 <= n <= 10^5`
  * `2 <= edges.length <= 10^5`
  * `edges[i].length == 2`
  * `1 <= a_i, b_i <= n`
  * `a_i != b_i`
  * There are no repeated edges.

---

## ☕ Java Solutions

### 💡 Approach 1: Add Edges to Make Degrees of All Nodes Even (2508Q) — [`Solution2508_AddEdgesToMakeDegreesOfAllNodesEven.java`](./Solution2508_AddEdgesToMakeDegreesOfAllNodesEven.java)

#### 📝 Explanation

**Intuition**

In any graph, the sum of all node degrees is always even. To make every node's degree even, we only need to focus on the nodes that currently have **odd degree**.

* If no nodes have odd degree → already valid.
* If 2 nodes have odd degree → we need to connect them directly, or via an intermediate node.
* If 4 nodes have odd degree → we need to pair them into two disjoint edges.
* Otherwise (>4 odd nodes) → impossible with at most 2 edges.

This reduces the problem to checking connectivity constraints between a small set of odd-degree nodes.

---

**Approach**

1. **Build adjacency sets**: Use a hash map (or set per node) to quickly check if an edge already exists.
2. **Find odd-degree nodes**: Traverse all nodes and collect those with odd degree.
3. **Check cases**:

   * **0 odd nodes** → return `true`.
   * **2 odd nodes (a, b)** →

     * If `a` and `b` are not directly connected → add edge → return `true`.
     * Else, check if there exists any node `c` that is not connected to both → `(a, c)` and `(b, c)` → return `true`.
   * **4 odd nodes (a, b, c, d)** → check if they can be paired without existing edges (try all 3 pairings).
   * Otherwise → return `false`.

---

**Complexity**

* **Time complexity:**

  * Building adjacency: `O(m)` where `m = edges.length`.
  * Checking odd nodes: `O(n)`.
  * Edge checks: constant-time `O(1)` using sets.
  * Overall: **`O(n + m)`**.

* **Space complexity:**

  * Adjacency list: `O(n + m)`.
  * Odd-degree nodes: at most 4.
  * Overall: **`O(n + m)`**.

---

**Programming Languages**

---

**Result**

This solution correctly determines whether it is possible to add at most two edges so that all nodes in the graph have even degrees.

---

_Explanation source: [original post](https://leetcode.com/problems/add-edges-to-make-degrees-of-all-nodes-even/solutions/7118040/)_

```java
import java.util.*;

public class Solution2508_AddEdgesToMakeDegreesOfAllNodesEven {
    public boolean isPossible(int n, List<List<Integer>> edges) {
        Set<Integer>[] g = new Set[n + 1];
        Arrays.setAll(g, k -> new HashSet<>());
        for (var e : edges) {
            int a = e.get(0), b = e.get(1);
            g[a].add(b);
            g[b].add(a);
        }
        List<Integer> vs = new ArrayList<>();
        for (int i = 1; i <= n; ++i) {
            if (g[i].size() % 2 == 1) {
                vs.add(i);
            }
        }
        if (vs.size() == 0) {
            return true;
        }
        if (vs.size() == 2) {
            int a = vs.get(0), b = vs.get(1);
            if (!g[a].contains(b)) {
                return true;
            }
            for (int c = 1; c <= n; ++c) {
                if (a != c && b != c && !g[a].contains(c) && !g[c].contains(b)) {
                    return true;
                }
            }
            return false;
        }
        if (vs.size() == 4) {
            int a = vs.get(0), b = vs.get(1), c = vs.get(2), d = vs.get(3);
            if (!g[a].contains(b) && !g[c].contains(d)) {
                return true;
            }
            if (!g[a].contains(c) && !g[b].contains(d)) {
                return true;
            }
            if (!g[a].contains(d) && !g[b].contains(c)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2508_AddEdgesToMakeDegreesOfAllNodesEvenTest.java`](../../../../../../test/java/leetcode/arrays/lc_2508_add_edges_to_make_degrees_of_all_nodes_even/java/Solution2508_AddEdgesToMakeDegreesOfAllNodesEvenTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
