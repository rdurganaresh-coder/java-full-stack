<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1443 — Minimum Time to Collect All Apples in a Tree

### *Trees & Tries · Hash Table, Tree, Depth-First Search, Breadth-First Search, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1443** | 🟡 Medium | Hash Table, Tree, Depth-First Search, Breadth-First Search, DP on Trees | [`Solution1443_MinimumTimeToCollectAllApplesInATree.java`](./Solution1443_MinimumTimeToCollectAllApplesInATree.java) | [Open Problem](https://leetcode.com/problems/minimum-time-to-collect-all-apples-in-a-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an undirected tree consisting of `n` vertices numbered from `0` to `n-1`, which has some apples in their vertices. You spend 1 second to walk over one edge of the tree. _Return the minimum time in seconds you have to spend to collect all apples in the tree, starting at**vertex 0** and coming back to this vertex._

The edges of the undirected tree are given in the array `edges`, where `edges[i] = [a_i, b_i]` means that exists an edge connecting the vertices `a_i` and `b_i`. Additionally, there is a boolean array `hasApple`, where `hasApple[i] = true` means that vertex `i` has an apple; otherwise, it does not have any apple.

**Example 1:**

![](./images/lc_1443_minimum_time_to_collect_all_apples_in_a_tree_img1.png)
    
    
    **Input:** n = 7, edges = [[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]], hasApple = [false,false,true,false,true,true,false]
    **Output:** 8 
    **Explanation:** The figure above represents the given tree where red vertices have an apple. One optimal path to collect all apples is shown by the green arrows.  
    

**Example 2:**

![](./images/lc_1443_minimum_time_to_collect_all_apples_in_a_tree_img2.png)
    
    
    **Input:** n = 7, edges = [[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]], hasApple = [false,false,true,false,false,true,false]
    **Output:** 6
    **Explanation:** The figure above represents the given tree where red vertices have an apple. One optimal path to collect all apples is shown by the green arrows.  
    

**Example 3:**
    
    
    **Input:** n = 7, edges = [[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]], hasApple = [false,false,false,false,false,false,false]
    **Output:** 0
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= a_i < b_i <= n - 1`
  * `hasApple.length == n`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1443_MinimumTimeToCollectAllApplesInATree.java`](./Solution1443_MinimumTimeToCollectAllApplesInATree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Key idea**
Whenever you are at a node, say p, you will collect all apples in p\u2019s subtree before returning back to the original root. This will avoid traveling the same path multiple times.
Say, root is where we start, p is a node in the tree and p has two children - child1, child2 - and both of them have an apple each.
`root -> p -> child1 -> p -> child2 -> p -> root `is always going to be better than
`root-> p -> child1 -> p -> root -> p -> child2 -> p -> root`.

So now it becomes a simple graph traversal problem, particularly DFS where we visit all children of the node first and then go back the other nodes.

**Algorithm**
1. Because you have the list of edges, construct the graph first to have a better representation of the graph.
2. For each node, check if any of its children have apples and find the total cost in terms of time in seconds of collecting those.
3. If there is at least one child with an apple, then we have to collect it. So we will also have to add the cost (time required) of reaching that node.
4. return the total time.

Following image should help in understanding better.

Let me know if something is unclear and I will fix it. :)
Thanks.

**[EDIT]**
It looks like some cases were failing because I assumed I won\'t need the bidirectional graph. As correctly pointed out by @hiepit, I was wrong. Fixed the code. :)

**C++**

**Java**

**Python 3** (Thanks to @venetor for this Python 3 solution.)

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-collect-all-apples-in-a-tree/solutions/623673/)_

```java
import java.util.*;

public class Solution1443_MinimumTimeToCollectAllApplesInATree {
    public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1443_MinimumTimeToCollectAllApplesInATreeTest.java`](../../../../../../test/java/leetcode/trees/lc_1443_minimum_time_to_collect_all_apples_in_a_tree/java/Solution1443_MinimumTimeToCollectAllApplesInATreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
