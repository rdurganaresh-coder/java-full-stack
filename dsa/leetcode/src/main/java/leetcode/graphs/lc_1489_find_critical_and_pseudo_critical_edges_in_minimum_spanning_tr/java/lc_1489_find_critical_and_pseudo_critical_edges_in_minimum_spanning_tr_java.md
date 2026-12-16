<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #1489 — Find Critical and Pseudo-Critical Edges in Minimum Spanning Tree

### *Graphs & Shortest Path · Union-Find, Graph Theory, Sorting, Minimum Spanning Tree, Strongly Connected Component, Prim's Algorithm, Kruskal's Algorithm, Borůvka's Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1489** | 🔴 Hard | Union-Find, Graph Theory, Sorting, Minimum Spanning Tree, Strongly Connected Component, Prim's Algorithm, Kruskal's Algorithm, Borůvka's Algorithm | [`Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree.java`](./Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree.java) | [Open Problem](https://leetcode.com/problems/find-critical-and-pseudo-critical-edges-in-minimum-spanning-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a weighted undirected connected graph with `n` vertices numbered from `0` to `n - 1`, and an array `edges` where `edges[i] = [a_i, b_i, weight_i]` represents a bidirectional and weighted edge between nodes `a_i` and `b_i`. A minimum spanning tree (MST) is a subset of the graph's edges that connects all vertices without cycles and with the minimum possible total edge weight.

Find _all the critical and pseudo-critical edges in the given graph's minimum spanning tree (MST)_. An MST edge whose deletion from the graph would cause the MST weight to increase is called a  _critical edge_. On the other hand, a pseudo-critical edge is that which can appear in some MSTs but not all.

Note that you can return the indices of the edges in any order.

**Example 1:**

![](./images/lc_1489_find_critical_and_pseudo_critical_edges_in_minimum_spanning_tr_img1.png)
    
    
    **Input:** n = 5, edges = [[0,1,1],[1,2,1],[2,3,2],[0,3,2],[0,4,3],[3,4,3],[1,4,6]]
    **Output:** [[0,1],[2,3,4,5]]
    **Explanation:** The figure above describes the graph.
    The following figure shows all the possible MSTs:
    ![](./images/lc_1489_find_critical_and_pseudo_critical_edges_in_minimum_spanning_tr_img2.png)
    Notice that the two edges 0 and 1 appear in all MSTs, therefore they are critical edges, so we return them in the first list of the output.
    The edges 2, 3, 4, and 5 are only part of some MSTs, therefore they are considered pseudo-critical edges. We add them to the second list of the output.
    

**Example 2:**

![](./images/lc_1489_find_critical_and_pseudo_critical_edges_in_minimum_spanning_tr_img3.png)
    
    
    **Input:** n = 4, edges = [[0,1,1],[1,2,1],[2,3,1],[0,3,1]]
    **Output:** [[],[0,1,2,3]]
    **Explanation:** We can observe that since all 4 edges have equal weight, choosing any 3 edges from the given 4 will yield an MST. Therefore all 4 edges are pseudo-critical.
    

**Constraints:**

  * `2 <= n <= 100`
  * `1 <= edges.length <= min(200, n * (n - 1) / 2)`
  * `edges[i].length == 3`
  * `0 <= a_i < b_i < n`
  * `1 <= weight_i <= 1000`
  * All pairs `(a_i, b_i)` are **distinct**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree.java`](./Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

---

**Problem Explanation**

The problem you\'re solving is related to Minimum Spanning Trees (MSTs). You\'re asked to classify the edges of a graph into two categories: **critical** and **pseudo-critical** edges.

- **Critical Edges**: These are the edges that must be part of every possible MST. Removing these edges from the graph increases the MST weight.
- **Pseudo-Critical Edges**: These edges can be included in the MST without affecting the overall weight of the MST. They are part of some, but not all, MSTs.

Given `n` nodes and `edges`, where each edge connects two nodes with a certain weight, the goal is to determine which edges are critical and which are pseudo-critical.

**Approach**

The approach to solving this problem involves using **Kruskal\'s algorithm** for MSTs and exploring the role of each edge by simulating its presence or absence in the MST construction process.

1. **Step 1**: Find the MST for the graph using Kruskal\u2019s algorithm. This MST will give the minimum weight.
2. **Step 2**: For each edge:
    - **Critical Check**: Remove the edge and compute the MST without it. If the MST weight increases, then this edge is **critical**.
    - **Pseudo-Critical Check**: Force the inclusion of the edge at the beginning of the MST. If the MST weight remains the same, then this edge is **pseudo-critical**.

**Key Concepts**

- **Union-Find/Disjoint Set**: This data structure helps in determining whether two nodes belong to the same component. It\'s used to construct the MST efficiently.
- **Kruskal\u2019s Algorithm**: A greedy algorithm to find the MST. It sorts all edges by weight and adds them one by one to the MST while avoiding cycles using the Union-Find structure.

**Solution Breakdown**

1. **Union-Find Class**:
   - This class helps maintain and merge the connected components of nodes in the graph.
   - `findParent(p)` finds the root of a node, applying path compression to make future queries faster.
   - `union(u, v)` merges the components containing `u` and `v`.

2. **Main Algorithm**:
   - **Sorting Edges**: First, edges are sorted by weight to apply Kruskal\'s algorithm.
   - **MST Calculation**: The function `findMST` is used to compute the MST weight. You can block an edge (remove it) or force an edge (add it upfront).
   - **Critical and Pseudo-Critical Check**:
     - For each edge, you calculate two alternative MSTs:
       1. **Without the edge**: If the MST weight increases, the edge is critical.
       2. **With the edge forcibly included**: If the MST weight remains the same, the edge is pseudo-critical.

**Code Explanation (C++ Version)**

- **Union-Find Class**: Implements the `findParent` and `union` operations to track and merge components during MST construction.

- **findCriticalAndPseudoCriticalEdges Function**:
  - First, a reference MST is calculated using all edges.
  - Then, for each edge:
    - Calculate the MST without that edge (critical check).
    - Calculate the MST with that edge forcibly included (pseudo-critical check).

- **findMST Function**:
  - Implements Kruskal\'s algorithm to find the MST.
  - You can skip an edge (for critical check) or include an edge upfront (for pseudo-critical check).
  - The function ensures all nodes are connected; otherwise, the graph isn\'t fully connected, and the result is invalid.

**Complexity**

- **Time Complexity**: Sorting the edges takes \\(O(E \\log E)\\), and each MST computation involves Union-Find operations on \\(n\\) nodes and \\(E\\) edges, leading to an overall complexity of \\(O(E \\log E + E \\cdot \\alpha(n))\\), where \\(\\alpha(n)\\) is the inverse Ackermann function, which is nearly constant.
- **Space Complexity**: The space complexity is \\(O(n + E)\\) due to the Union-Find data structure and storing the edges.

**Conclusion**

This approach efficiently classifies the edges into critical and pseudo-critical categories using MST properties and the Union-Find data structure. By simulating edge removal or inclusion, you determine the role of each edge in the MST.

---

---

---

_Explanation source: [original post](https://leetcode.com/problems/find-critical-and-pseudo-critical-edges-in-minimum-spanning-tree/solutions/3929059/)_

```java
import java.util.*;

public class Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTree {
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTreeTest.java`](../../../../../../test/java/leetcode/graphs/lc_1489_find_critical_and_pseudo_critical_edges_in_minimum_spanning_tr/java/Solution1489_FindCriticalAndPseudoCriticalEdgesInMinimumSpanningTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
