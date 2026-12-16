<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #1192 — Critical Connections in a Network

### *Graphs & Shortest Path · Depth-First Search, Graph Theory, Biconnected Component, Bridge (Graph)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1192** | 🔴 Hard | Depth-First Search, Graph Theory, Biconnected Component, Bridge (Graph) | [`Solution1192_CriticalConnectionsInANetwork.java`](./Solution1192_CriticalConnectionsInANetwork.java) | [Open Problem](https://leetcode.com/problems/critical-connections-in-a-network/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` servers numbered from `0` to `n - 1` connected by undirected server-to-server `connections` forming a network where `connections[i] = [a_i, b_i]` represents a connection between servers `a_i` and `b_i`. Any server can reach other servers directly or indirectly through the network.

A _critical connection_ is a connection that, if removed, will make some servers unable to reach some other server.

Return all critical connections in the network in any order.

**Example 1:**

![](./images/lc_1192_critical_connections_in_a_network_img1.png)
    
    
    **Input:** n = 4, connections = [[0,1],[1,2],[2,0],[1,3]]
    **Output:** [[1,3]]
    **Explanation:** [[3,1]] is also accepted.
    

**Example 2:**
    
    
    **Input:** n = 2, connections = [[0,1]]
    **Output:** [[0,1]]
    

**Constraints:**

  * `2 <= n <= 10^5`
  * `n - 1 <= connections.length <= 10^5`
  * `0 <= a_i, b_i <= n - 1`
  * `a_i != b_i`
  * There are no repeated connections.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1192_CriticalConnectionsInANetwork.java`](./Solution1192_CriticalConnectionsInANetwork.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

If we think of the network and its connections like an undirected graph and its edges, then a critical connection, as defined by this problem, is the same as a bridge in the graph. To find out which edges are bridges, we can employ **Tarjan\'s Bridge-Finding Algorithm** (**TBFA**).

TBFA is a bit like a combination of a **depth-first search** (**DFS**) approach with **recursion** and a **union-find**. IN TBFA, we do a recursive DFS on our graph and for each node we keep track of the earliest node that we can circle back around to reach. By doing this, we can identify whether a given edge is a bridge because the far node doesn\'t lead back to any other earlier node.

To implement our TBFA, the first thing we have to do is to construct an **edge map** (**edgeMap**) from the **connections** list. Each key in our edge map should correspond to a specific node, and its value should be an array of each adjacent node to the key node.

We\'ll also need separate arrays to store the discovery time (**disc**) and the lowest future node (**low**) for each node, as well as a **time** counter to use with **disc**.

For our recursive DFS helper (**dfs**), each newly-visited node should set its initial value for both **disc** and **low** to the current value of **time** before **time** is incremented. (_Note: If we start **time** at **1** instead of **0**, we can use either **disc** or **low** as a visited array, rather than having to keep a separate array for the purpose. Any non-zero value in the chosen array will then represent a visited state for the given node._)

Then we recursively call **dfs** on each of the unvisited adjacent nodes (**next**) of the current node (**curr**). If one of the possible **next** nodes is an earlier node (**disc[next] < low[curr]**), then we\'ve found a loop and we should update the **low** value for the current node. As each layer of the recursive function backtracks, it will propagate this value of **low** back down the chain.

If, after backtracking, the value of **low[next]** is still higher than **disc[curr]**, then there is no looped connection, meaning that the edge between **curr** and **next** is a bridge, so we should add it to our answer array (**ans**).

Once the **dfs** helper function has completed its traversal, we can **return ans**.

---

**Implementation**

Javascript strangely runs significantly faster with a regular object rather than a **Map()**.

---

**Javascript Code**

The best result for the code below is **652ms / 106.0MB** (beats 100% / 78%).

---

**Python Code**

The best result for the code below is **2248ms / 85.9MB** (beats 79% / 69%).

---

**Java Code**

The best result for the code below is **130ms / 94.2MB** (beats 57% / 98%).

---

**C++ Code**

The best result for the code below is **652ms / 210.3MB** (beats 32% / 16%).

_Explanation source: [original post](https://leetcode.com/problems/critical-connections-in-a-network/solutions/1174196/)_

```java
import java.util.*;

public class Solution1192_CriticalConnectionsInANetwork {
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1192_CriticalConnectionsInANetworkTest.java`](../../../../../../test/java/leetcode/graphs/lc_1192_critical_connections_in_a_network/java/Solution1192_CriticalConnectionsInANetworkTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
