<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3067 — Count Pairs of Connectable Servers in a Weighted Tree Network

### *Trees & Tries · Array, Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3067** | 🟡 Medium | Array, Tree, Depth-First Search | [`Solution3067_CountPairsOfConnectableServersInAWeightedTreeNetwork.java`](./Solution3067_CountPairsOfConnectableServersInAWeightedTreeNetwork.java) | [Open Problem](https://leetcode.com/problems/count-pairs-of-connectable-servers-in-a-weighted-tree-network/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an unrooted weighted tree with `n` vertices representing servers numbered from `0` to `n - 1`, an array `edges` where `edges[i] = [a_i, b_i, weight_i]` represents a bidirectional edge between vertices `a_i` and `b_i` of weight `weight_i`. You are also given an integer `signalSpeed`.

Two servers `a` and `b` are **connectable** through a server `c` if:

  * `a < b`, `a != c` and `b != c`.
  * The distance from `c` to `a` is divisible by `signalSpeed`.
  * The distance from `c` to `b` is divisible by `signalSpeed`.
  * The path from `c` to `b` and the path from `c` to `a` do not share any edges.



Return _an integer array_ `count` _of length_ `n` _where_ `count[i]` _is the**number** of server pairs that are **connectable** through_ _the server_ `i`.

**Example 1:**

![](./images/lc_3067_count_pairs_of_connectable_servers_in_a_weighted_tree_network_img1.png)
    
    
    **Input:** edges = [[0,1,1],[1,2,5],[2,3,13],[3,4,9],[4,5,2]], signalSpeed = 1
    **Output:** [0,4,6,6,4,0]
    **Explanation:** Since signalSpeed is 1, count[c] is equal to the number of pairs of paths that start at c and do not share any edges.
    In the case of the given path graph, count[c] is equal to the number of servers to the left of c multiplied by the servers to the right of c.
    

**Example 2:**

![](./images/lc_3067_count_pairs_of_connectable_servers_in_a_weighted_tree_network_img2.png)
    
    
    **Input:** edges = [[0,6,3],[6,5,3],[0,3,1],[3,2,7],[3,1,6],[3,4,2]], signalSpeed = 3
    **Output:** [2,0,0,0,0,0,2]
    **Explanation:** Through server 0, there are 2 pairs of connectable servers: (4, 5) and (4, 6).
    Through server 6, there are 2 pairs of connectable servers: (4, 5) and (0, 5).
    It can be shown that no two servers are connectable through servers other than 0 and 6.
    

**Constraints:**

  * `2 <= n <= 1000`
  * `edges.length == n - 1`
  * `edges[i].length == 3`
  * `0 <= a_i, b_i < n`
  * `edges[i] = [a_i, b_i, weight_i]`
  * `1 <= weight_i <= 10^6`
  * `1 <= signalSpeed <= 10^6`
  * The input is generated such that `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3067_CountPairsOfConnectableServersInAWeightedTreeNetwork.java`](./Solution3067_CountPairsOfConnectableServersInAWeightedTreeNetwork.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Understand Question clearly and draw few test cases for better understanding

**Easy Video Explanation**

Try for atleast 20 mins then you can watch the video Solution

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(N*N)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    O(N)

**If you like the solution Please Upvote and subscribe to my youtube channel**

***It Motivates me to record more videos***

*Thank you* \uD83D\uDE00

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-of-connectable-servers-in-a-weighted-tree-network/solutions/4811490/)_

```java
import java.util.*;

public class Solution3067_CountPairsOfConnectableServersInAWeightedTreeNetwork {
    public int[] countPairsOfConnectableServers(int[][] edges, int signalSpeed) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3067_CountPairsOfConnectableServersInAWeightedTreeNetworkTest.java`](../../../../../../test/java/leetcode/trees/lc_3067_count_pairs_of_connectable_servers_in_a_weighted_tree_network/java/Solution3067_CountPairsOfConnectableServersInAWeightedTreeNetworkTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
