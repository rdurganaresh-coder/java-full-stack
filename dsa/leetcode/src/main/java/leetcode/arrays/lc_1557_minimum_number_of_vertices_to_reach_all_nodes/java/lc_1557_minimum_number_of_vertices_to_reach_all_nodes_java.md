<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1557 — Minimum Number of Vertices to Reach All Nodes

### *Arrays, Hashing & Greedy · Graph Theory, Directed Acyclic Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1557** | 🟡 Medium | Graph Theory, Directed Acyclic Graph | [`Solution1557_MinimumNumberOfVerticesToReachAllNodes.java`](./Solution1557_MinimumNumberOfVerticesToReachAllNodes.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-vertices-to-reach-all-nodes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a**directed acyclic graph** , with `n` vertices numbered from `0` to `n-1`, and an array `edges` where `edges[i] = [from_i, to_i]` represents a directed edge from node `from_i` to node `to_i`.

Find _the smallest set of vertices from which all nodes in the graph are reachable_. It's guaranteed that a unique solution exists.

Notice that you can return the vertices in any order.

**Example 1:**

![](./images/lc_1557_minimum_number_of_vertices_to_reach_all_nodes_img1.png)
    
    
    **Input:** n = 6, edges = [[0,1],[0,2],[2,5],[3,4],[4,2]]
    **Output:** [0,3]
    **Explanation:** It's not possible to reach all the nodes from a single vertex. From 0 we can reach [0,1,2,5]. From 3 we can reach [3,4,2,5]. So we output [0,3].

**Example 2:**

![](./images/lc_1557_minimum_number_of_vertices_to_reach_all_nodes_img2.png)
    
    
    **Input:** n = 5, edges = [[0,1],[2,1],[3,1],[1,4],[2,4]]
    **Output:** [0,2,3]
    **Explanation:** Notice that vertices 0, 3 and 2 are not reachable from any other node, so we must include them. Also any of these vertices can reach nodes 1 and 4.
    

**Constraints:**

  * `2 <= n <= 10^5`
  * `1 <= edges.length <= min(10^5, n * (n - 1) / 2)`
  * `edges[i].length == 2`
  * `0 <= from_i, to_i < n`
  * All pairs `(from_i, to_i)` are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1557_MinimumNumberOfVerticesToReachAllNodes.java`](./Solution1557_MinimumNumberOfVerticesToReachAllNodes.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Video Solution (`Aryan Mittal`) - Link in LeetCode Profile**

`Minimum Number of Vertices to Reach All Nodes` by `Aryan Mittal`

**Approach & Intution**

*time complexity : $$O(E + V)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-vertices-to-reach-all-nodes/solutions/3536357/)_

```java
import java.util.*;

public class Solution1557_MinimumNumberOfVerticesToReachAllNodes {
    public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
        int[] incoming = new int[n];
        for(List<Integer> ls: edges){
            int in = ls.get(1);
            incoming[in]++; 
        }
        List<Integer> res = new ArrayList<>();
        for(int i=0; i<n; i++){
            if(incoming[i] == 0)
                res.add(i);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1557_MinimumNumberOfVerticesToReachAllNodesTest.java`](../../../../../../test/java/leetcode/arrays/lc_1557_minimum_number_of_vertices_to_reach_all_nodes/java/Solution1557_MinimumNumberOfVerticesToReachAllNodesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
