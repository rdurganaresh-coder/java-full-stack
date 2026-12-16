<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1319 — Number of Operations to Make Network Connected

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1319** | 🟡 Medium | Depth-First Search, Breadth-First Search, Union-Find, Graph Theory | [`Solution1319_NumberOfOperationsToMakeNetworkConnected.java`](./Solution1319_NumberOfOperationsToMakeNetworkConnected.java) | [Open Problem](https://leetcode.com/problems/number-of-operations-to-make-network-connected/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` computers numbered from `0` to `n - 1` connected by ethernet cables `connections` forming a network where `connections[i] = [a_i, b_i]` represents a connection between computers `a_i` and `b_i`. Any computer can reach any other computer directly or indirectly through the network.

You are given an initial computer network `connections`. You can extract certain cables between two directly connected computers, and place them between any pair of disconnected computers to make them directly connected.

Return _the minimum number of times you need to do this in order to make all the computers connected_. If it is not possible, return `-1`.

**Example 1:**

![](./images/lc_1319_number_of_operations_to_make_network_connected_img1.png)
    
    
    **Input:** n = 4, connections = [[0,1],[0,2],[1,2]]
    **Output:** 1
    **Explanation:** Remove cable between computer 1 and 2 and place between computers 1 and 3.
    

**Example 2:**

![](./images/lc_1319_number_of_operations_to_make_network_connected_img2.png)
    
    
    **Input:** n = 6, connections = [[0,1],[0,2],[0,3],[1,2],[1,3]]
    **Output:** 2
    

**Example 3:**
    
    
    **Input:** n = 6, connections = [[0,1],[0,2],[0,3],[1,2]]
    **Output:** -1
    **Explanation:** There are not enough cables.
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= connections.length <= min(n * (n - 1) / 2, 10^5)`
  * `connections[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * There are no repeated connections.
  * No two computers are connected by more than one cable.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1319_NumberOfOperationsToMakeNetworkConnected.java`](./Solution1319_NumberOfOperationsToMakeNetworkConnected.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach & Intuition**

Although the same problem of finding number of component can be solved by `BFS`, `DFS` & also with help of `Union Find` but DFS is the most easiest and intuitive way.

_Explanation source: [original post](https://leetcode.com/problems/number-of-operations-to-make-network-connected/solutions/3330446/)_

```java
import java.util.*;

public class Solution1319_NumberOfOperationsToMakeNetworkConnected {
    public int makeConnected(int n, int[][] connections) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1319_NumberOfOperationsToMakeNetworkConnectedTest.java`](../../../../../../test/java/leetcode/arrays/lc_1319_number_of_operations_to_make_network_connected/java/Solution1319_NumberOfOperationsToMakeNetworkConnectedTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
