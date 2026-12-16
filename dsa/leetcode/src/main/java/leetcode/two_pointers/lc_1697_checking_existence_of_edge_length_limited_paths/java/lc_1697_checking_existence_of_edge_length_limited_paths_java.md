<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1697 — Checking Existence of Edge Length Limited Paths

### *Sliding Window & Two Pointers · Array, Two Pointers, Union-Find, Graph Theory, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1697** | 🔴 Hard | Array, Two Pointers, Union-Find, Graph Theory, Sorting | [`Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths.java`](./Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths.java) | [Open Problem](https://leetcode.com/problems/checking-existence-of-edge-length-limited-paths/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An undirected graph of `n` nodes is defined by `edgeList`, where `edgeList[i] = [u_i, v_i, dis_i]` denotes an edge between nodes `u_i` and `v_i` with distance `dis_i`. Note that there may be **multiple** edges between two nodes.

Given an array `queries`, where `queries[j] = [p_j, q_j, limit_j]`, your task is to determine for each `queries[j]` whether there is a path between `p_j` and `q_j`_ such that each edge on the path has a distance **strictly less than** `limit_j` .

Return _a**boolean array** _`answer` _, where_`answer.length == queries.length` _and the_`j^th` _value of_`answer` _is_`true` _if there is a path for_`queries[j]`_is_`true` _, and_`false` _otherwise_.

**Example 1:**

![](./images/lc_1697_checking_existence_of_edge_length_limited_paths_img1.png)
    
    
    **Input:** n = 3, edgeList = [[0,1,2],[1,2,4],[2,0,8],[1,0,16]], queries = [[0,1,2],[0,2,5]]
    **Output:** [false,true]
    **Explanation:** The above figure shows the given graph. Note that there are two overlapping edges between 0 and 1 with distances 2 and 16.
    For the first query, between 0 and 1 there is no path where each distance is less than 2, thus we return false for this query.
    For the second query, there is a path (0 -> 1 -> 2) of two edges with distances less than 5, thus we return true for this query.
    

**Example 2:**

![](./images/lc_1697_checking_existence_of_edge_length_limited_paths_img2.png)
    
    
    **Input:** n = 5, edgeList = [[0,1,10],[1,2,5],[2,3,9],[3,4,13]], queries = [[0,4,14],[1,4,13]]
    **Output:** [true,false]
    **Explanation:** The above figure shows the given graph.
    

**Constraints:**

  * `2 <= n <= 10^5`
  * `1 <= edgeList.length, queries.length <= 10^5`
  * `edgeList[i].length == 3`
  * `queries[j].length == 3`
  * `0 <= u_i, v_i, p_j, q_j <= n - 1`
  * `u_i != v_i`
  * `p_j != q_j`
  * `1 <= dis_i, limit_j <= 10^9`
  * There may be **multiple** edges between two nodes.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths.java`](./Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Video Solution (`Aryan Mittal`) - Link in LeetCode Profile**

`Checking Existence of Edge Length Limited Paths` by `Aryan Mittal`

**Approach & Intution**

_Explanation source: [original post](https://leetcode.com/problems/checking-existence-of-edge-length-limited-paths/solutions/3464929/)_

```java
import java.util.*;

public class Solution1697_CheckingExistenceOfEdgeLengthLimitedPaths {
    public boolean[] distanceLimitedPathsExist(int n, int[][] edgeList, int[][] queries) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1697_CheckingExistenceOfEdgeLengthLimitedPathsTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1697_checking_existence_of_edge_length_limited_paths/java/Solution1697_CheckingExistenceOfEdgeLengthLimitedPathsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
