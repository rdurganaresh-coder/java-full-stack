<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2421 — Number of Good Paths

### *Trees & Tries · Array, Hash Table, Tree, Union-Find, Graph Theory, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2421** | 🔴 Hard | Array, Hash Table, Tree, Union-Find, Graph Theory, Sorting | [`Solution2421_NumberOfGoodPaths.java`](./Solution2421_NumberOfGoodPaths.java) | [Open Problem](https://leetcode.com/problems/number-of-good-paths/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a tree (i.e. a connected, undirected graph with no cycles) consisting of `n` nodes numbered from `0` to `n - 1` and exactly `n - 1` edges.

You are given a **0-indexed** integer array `vals` of length `n` where `vals[i]` denotes the value of the `i^th` node. You are also given a 2D integer array `edges` where `edges[i] = [a_i, b_i]` denotes that there exists an **undirected** edge connecting nodes `a_i` and `b_i`.

A **good path** is a simple path that satisfies the following conditions:

  1. The starting node and the ending node have the **same** value.
  2. All nodes between the starting node and the ending node have values **less than or equal to** the starting node (i.e. the starting node's value should be the maximum value along the path).



Return _the number of distinct good paths_.

Note that a path and its reverse are counted as the **same** path. For example, `0 -> 1` is considered to be the same as `1 -> 0`. A single node is also considered as a valid path.

**Example 1:**

![](./images/lc_2421_number_of_good_paths_img1.png)
    
    
    **Input:** vals = [1,3,2,1,3], edges = [[0,1],[0,2],[2,3],[2,4]]
    **Output:** 6
    **Explanation:** There are 5 good paths consisting of a single node.
    There is 1 additional good path: 1 -> 0 -> 2 -> 4.
    (The reverse path 4 -> 2 -> 0 -> 1 is treated as the same as 1 -> 0 -> 2 -> 4.)
    Note that 0 -> 2 -> 3 is not a good path because vals[2] > vals[0].
    

**Example 2:**

![](./images/lc_2421_number_of_good_paths_img2.png)
    
    
    **Input:** vals = [1,1,2,2,3], edges = [[0,1],[1,2],[2,3],[2,4]]
    **Output:** 7
    **Explanation:** There are 5 good paths consisting of a single node.
    There are 2 additional good paths: 0 -> 1 and 2 -> 3.
    

**Example 3:**

![](./images/lc_2421_number_of_good_paths_img3.png)
    
    
    **Input:** vals = [1], edges = []
    **Output:** 1
    **Explanation:** The tree consists of only one node, so there is one good path.
    

**Constraints:**

  * `n == vals.length`
  * `1 <= n <= 3 * 10^4`
  * `0 <= vals[i] <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2421_NumberOfGoodPaths.java`](./Solution2421_NumberOfGoodPaths.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**
1. We will create `adjacent list` for each node where we will store `only those edges which are less than or equal to current node`.
2. Then we will create another `map` where we will put all the nodes with same value in one vector. As map stores in `sorted order`, we will look at `smaller values first`.
3. We will use `Union Find` data structure to create components of edges.
4. Then we will use `cnt * (cnt - 1) / 2` to count the number of good paths in each component.

**Edit 1**
**Why we are storing equal values in map and checking smaller values first**?
 Because we need to check value from small to large. For each value vector group to connect to the current union, so that they are the the largest nodes which meets both conditions for a good path.

**Diagram Example**

**C++ Code**

<details>
<summary> Java Code (Credits : @ssmegentle) </summary>

</details>

<details>
<summary> Python Code (Credits : @Himanshu3889) </summary>

</details>

_Explanation source: [original post](https://leetcode.com/problems/number-of-good-paths/solutions/2621772/)_

```java
import java.util.*;

public class Solution2421_NumberOfGoodPaths {
    public int numberOfGoodPaths(int[] vals, int[][] edges) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2421_NumberOfGoodPathsTest.java`](../../../../../../test/java/leetcode/trees/lc_2421_number_of_good_paths/java/Solution2421_NumberOfGoodPathsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
