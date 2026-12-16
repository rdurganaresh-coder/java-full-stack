<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2316 — Count Unreachable Pairs of Nodes in an Undirected Graph

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2316** | 🟡 Medium | Depth-First Search, Breadth-First Search, Union-Find, Graph Theory | [`Solution2316_CountUnreachablePairsOfNodesInAnUndirectedGraph.java`](./Solution2316_CountUnreachablePairsOfNodesInAnUndirectedGraph.java) | [Open Problem](https://leetcode.com/problems/count-unreachable-pairs-of-nodes-in-an-undirected-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n`. There is an **undirected** graph with `n` nodes, numbered from `0` to `n - 1`. You are given a 2D integer array `edges` where `edges[i] = [a_i, b_i]` denotes that there exists an **undirected** edge connecting nodes `a_i` and `b_i`.

Return _the**number of pairs** of different nodes that are **unreachable** from each other_.

**Example 1:**

![](./images/lc_2316_count_unreachable_pairs_of_nodes_in_an_undirected_graph_img1.png)
    
    
    **Input:** n = 3, edges = [[0,1],[0,2],[1,2]]
    **Output:** 0
    **Explanation:** There are no pairs of nodes that are unreachable from each other. Therefore, we return 0.
    

**Example 2:**

![](./images/lc_2316_count_unreachable_pairs_of_nodes_in_an_undirected_graph_img2.png)
    
    
    **Input:** n = 7, edges = [[0,2],[0,5],[2,4],[1,6],[5,4]]
    **Output:** 14
    **Explanation:** There are 14 pairs of nodes that are unreachable from each other:
    [[0,1],[0,3],[0,6],[1,2],[1,3],[1,4],[1,5],[2,3],[2,6],[3,4],[3,5],[3,6],[4,6],[5,6]].
    Therefore, we return 14.
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `0 <= edges.length <= 2 * 10^5`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * There are no repeated edges.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2316_CountUnreachablePairsOfNodesInAnUndirectedGraph.java`](./Solution2316_CountUnreachablePairsOfNodesInAnUndirectedGraph.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please UPVOTE \uD83D\uDC4D**

**!! BIG ANNOUNCEMENT !!**

Happy Learning, Cheers Guys \uD83D\uDE0A

**Approach**

The problem requires us to count the number of pairs of nodes that are unreachable from each other in an undirected graph. We can approach the problem using the concept of connected components. A connected component is a subgraph where all nodes are reachable from any node in the subgraph. If there are multiple connected components, then any two nodes in different components are unreachable from each other.

We can use a Depth-First Search (DFS) to traverse the graph and count the number of nodes in each connected component. We start with an unvisited node and count the number of nodes reachable from it using DFS. We add the product of this count and the number of visited nodes so far to our answer. We repeat the process with any remaining unvisited nodes until all nodes are visited.

**Intuition**

The intuition behind this approach is that any two nodes in the same connected component are reachable from each other, but any two nodes in different connected components are unreachable from each other. Therefore, we count the number of nodes in each connected component and add the product of the counts of nodes in different components to our answer. This way, we count all pairs of nodes that are unreachable from each other. We use DFS to traverse the graph and count the number of nodes in each connected component.

**Please UPVOTE \uD83D\uDC4D**

_Explanation source: [original post](https://leetcode.com/problems/count-unreachable-pairs-of-nodes-in-an-undirected-graph/solutions/3337487/)_

```java
import java.util.*;

public class Solution2316_CountUnreachablePairsOfNodesInAnUndirectedGraph {
    public long countPairs(int n, int[][] edges) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2316_CountUnreachablePairsOfNodesInAnUndirectedGraphTest.java`](../../../../../../test/java/leetcode/arrays/lc_2316_count_unreachable_pairs_of_nodes_in_an_undirected_graph/java/Solution2316_CountUnreachablePairsOfNodesInAnUndirectedGraphTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
