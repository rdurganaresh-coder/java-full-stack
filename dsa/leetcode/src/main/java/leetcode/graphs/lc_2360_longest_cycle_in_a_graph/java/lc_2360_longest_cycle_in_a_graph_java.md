<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2360 — Longest Cycle in a Graph

### *Graphs & Shortest Path · Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Kosaraju's Algorithm, Tarjan's SCC Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2360** | 🔴 Hard | Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Kosaraju's Algorithm, Tarjan's SCC Algorithm | [`Solution2360_LongestCycleInAGraph.java`](./Solution2360_LongestCycleInAGraph.java) | [Open Problem](https://leetcode.com/problems/longest-cycle-in-a-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **directed** graph of `n` nodes numbered from `0` to `n - 1`, where each node has **at most one** outgoing edge.

The graph is represented with a given **0-indexed** array `edges` of size `n`, indicating that there is a directed edge from node `i` to node `edges[i]`. If there is no outgoing edge from node `i`, then `edges[i] == -1`.

Return _the length of the**longest** cycle in the graph_. If no cycle exists, return `-1`.

A cycle is a path that starts and ends at the **same** node.

**Example 1:**

![](./images/lc_2360_longest_cycle_in_a_graph_img1.png)
    
    
    **Input:** edges = [3,3,4,2,3]
    **Output:** 3
    **Explanation:** The longest cycle in the graph is the cycle: 2 -> 4 -> 3 -> 2.
    The length of this cycle is 3, so 3 is returned.
    

**Example 2:**

![](./images/lc_2360_longest_cycle_in_a_graph_img2.png)
    
    
    **Input:** edges = [2,-1,3,1]
    **Output:** -1
    **Explanation:** There are no cycles in this graph.
    

**Constraints:**

  * `n == edges.length`
  * `2 <= n <= 10^5`
  * `-1 <= edges[i] < n`
  * `edges[i] != i`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2360_LongestCycleInAGraph.java`](./Solution2360_LongestCycleInAGraph.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Video Solution (`Aryan Mittal`)**

`Longest Cycle in a Graph` by `Aryan Mittal`

**Approach & Intution**

_Explanation source: [original post](https://leetcode.com/problems/longest-cycle-in-a-graph/solutions/3342721/)_

```java
import java.util.*;

public class Solution2360_LongestCycleInAGraph {
    public int longestCycle(int[] edges) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2360_LongestCycleInAGraphTest.java`](../../../../../../test/java/leetcode/graphs/lc_2360_longest_cycle_in_a_graph/java/Solution2360_LongestCycleInAGraphTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
