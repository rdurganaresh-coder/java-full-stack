<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1791 — Find Center of Star Graph

### *Arrays, Hashing & Greedy · Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1791** | 🟢 Easy | Graph Theory | [`Solution1791_FindCenterOfStarGraph_Approach1.java`](./Solution1791_FindCenterOfStarGraph_Approach1.java) · [`Solution1791_FindCenterOfStarGraph_Approach2.java`](./Solution1791_FindCenterOfStarGraph_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-center-of-star-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an undirected **star** graph consisting of `n` nodes labeled from `1` to `n`. A star graph is a graph where there is one **center** node and **exactly** `n - 1` edges that connect the center node with every other node.

You are given a 2D integer array `edges` where each `edges[i] = [u_i, v_i]` indicates that there is an edge between the nodes `u_i` and `v_i`. Return the center of the given star graph.

**Example 1:**

![](./images/lc_1791_find_center_of_star_graph_img1.png)
    
    
    **Input:** edges = [[1,2],[2,3],[4,2]]
    **Output:** 2
    **Explanation:** As shown in the figure above, node 2 is connected to every other node, so 2 is the center.
    

**Example 2:**
    
    
    **Input:** edges = [[1,2],[5,1],[1,3],[1,4]]
    **Output:** 1
    

**Constraints:**

  * `3 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `1 <= u_i, v_i <= n`
  * `u_i != v_i`
  * The given `edges` represent a valid star graph.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1791_FindCenterOfStarGraph_Approach1.java`](./Solution1791_FindCenterOfStarGraph_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Reading the description carefully helps here. Basically, a center node must appear in every edge.

**C++**

**Java**

_Explanation source: [original post](https://leetcode.com/problems/find-center-of-star-graph/solutions/1108319/)_

```java
import java.util.*;

public class Solution1791_FindCenterOfStarGraph_Approach1 {

    public int findCenter(int[][] edges) {
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] edge : edges) {
            degree.put(edge[0], degree.getOrDefault(edge[0], 0) + 1);
            degree.put(edge[1], degree.getOrDefault(edge[1], 0) + 1);
        }

        for (int node : degree.keySet()) {
            if (degree.get(node) == edges.length) {
                return node;
            }
        }

        return -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1791_FindCenterOfStarGraph_Approach2.java`](./Solution1791_FindCenterOfStarGraph_Approach2.java)

```java
import java.util.*;

public class Solution1791_FindCenterOfStarGraph_Approach2 {

    public int findCenter(int[][] edges) {
        int[] firstEdge = edges[0];
        int[] secondEdge = edges[1];

        return (firstEdge[0] == secondEdge[0] || firstEdge[0] == secondEdge[1])
            ? firstEdge[0]
            : firstEdge[1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1791_FindCenterOfStarGraph_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1791_find_center_of_star_graph/java/Solution1791_FindCenterOfStarGraph_Approach1Test.java)
- [`Solution1791_FindCenterOfStarGraph_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1791_find_center_of_star_graph/java/Solution1791_FindCenterOfStarGraph_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
