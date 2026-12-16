<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1766 — Tree of Coprimes

### *Trees & Tries · Array, Math, Tree, Depth-First Search, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1766** | 🔴 Hard | Array, Math, Tree, Depth-First Search, Number Theory | [`Solution1766_TreeOfCoprimes.java`](./Solution1766_TreeOfCoprimes.java) | [Open Problem](https://leetcode.com/problems/tree-of-coprimes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a tree (i.e., a connected, undirected graph that has no cycles) consisting of `n` nodes numbered from `0` to `n - 1` and exactly `n - 1` edges. Each node has a value associated with it, and the **root** of the tree is node `0`.

To represent this tree, you are given an integer array `nums` and a 2D array `edges`. Each `nums[i]` represents the `i^th` node's value, and each `edges[j] = [u_j, v_j]` represents an edge between nodes `u_j` and `v_j` in the tree.

Two values `x` and `y` are **coprime** if `gcd(x, y) == 1` where `gcd(x, y)` is the **greatest common divisor** of `x` and `y`.

An ancestor of a node `i` is any other node on the shortest path from node `i` to the **root**. A node is **not** considered an ancestor of itself.

Return _an array_`ans` _of size_`n`, _where_`ans[i]`_is the closest ancestor to node_`i` _such that_`nums[i]` _and_`nums[ans[i]]` are **coprime** , or `-1` _if there is no such ancestor_.

**Example 1:**

**![](./images/lc_1766_tree_of_coprimes_img1.png)**
    
    
    **Input:** nums = [2,3,3,2], edges = [[0,1],[1,2],[1,3]]
    **Output:** [-1,0,0,1]
    **Explanation:** In the above figure, each node's value is in parentheses.
    - Node 0 has no coprime ancestors.
    - Node 1 has only one ancestor, node 0. Their values are coprime (gcd(2,3) == 1).
    - Node 2 has two ancestors, nodes 1 and 0. Node 1's value is not coprime (gcd(3,3) == 3), but node 0's
      value is (gcd(2,3) == 1), so node 0 is the closest valid ancestor.
    - Node 3 has two ancestors, nodes 1 and 0. It is coprime with node 1 (gcd(3,2) == 1), so node 1 is its
      closest valid ancestor.
    

**Example 2:**

![](./images/lc_1766_tree_of_coprimes_img2.png)
    
    
    **Input:** nums = [5,6,10,2,3,6,15], edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]]
    **Output:** [-1,0,-1,0,0,0,-1]
    

**Constraints:**

  * `nums.length == n`
  * `1 <= nums[i] <= 50`
  * `1 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[j].length == 2`
  * `0 <= u_j, v_j < n`
  * `u_j != v_j`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1766_TreeOfCoprimes.java`](./Solution1766_TreeOfCoprimes.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. Create a `graph` from the input : `O(n)`.
2. Precompute the `gcd` for pair of numbers between `1 and 50` and store them in a (symmetric) `matrix`: `O(50*50)`.
3. Perform a `BFS` on the `graph`. While on the `BFS`, store the `parent node` of every `node` encountered in a map say `path`, and use the `path` to perform `Backtracking` to find the `ancestor` of the `current node` that is a coprime with the `current node` using the precomputed matrix:  `O(n logn)`.
5. Be sure to use `memoization` during the `Backtracking` to avoid `TLE` verdict.

_Explanation source: [original post](https://leetcode.com/problems/tree-of-coprimes/solutions/1686962/)_

```java
import java.util.*;

public class Solution1766_TreeOfCoprimes {
    public int[] getCoprimes(int[] nums, int[][] edges) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1766_TreeOfCoprimesTest.java`](../../../../../../test/java/leetcode/trees/lc_1766_tree_of_coprimes/java/Solution1766_TreeOfCoprimesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
