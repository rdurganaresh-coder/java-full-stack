<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1761 — Minimum Degree of a Connected Trio in a Graph

### *Arrays, Hashing & Greedy · Graph Theory, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1761** | 🔴 Hard | Graph Theory, Enumeration | [`Solution1761_MinimumDegreeOfAConnectedTrioInAGraph.java`](./Solution1761_MinimumDegreeOfAConnectedTrioInAGraph.java) | [Open Problem](https://leetcode.com/problems/minimum-degree-of-a-connected-trio-in-a-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an undirected graph. You are given an integer `n` which is the number of nodes in the graph and an array `edges`, where each `edges[i] = [u_i, v_i]` indicates that there is an undirected edge between `u_i` and `v_i`.

A **connected trio** is a set of **three** nodes where there is an edge between **every** pair of them.

The **degree of a connected trio** is the number of edges where one endpoint is in the trio, and the other is not.

Return _the**minimum** degree of a connected trio in the graph, or_ `-1` _if the graph has no connected trios._

**Example 1:**

![](./images/lc_1761_minimum_degree_of_a_connected_trio_in_a_graph_img1.png)
    
    
    **Input:** n = 6, edges = [[1,2],[1,3],[3,2],[4,1],[5,2],[3,6]]
    **Output:** 3
    **Explanation:** There is exactly one trio, which is [1,2,3]. The edges that form its degree are bolded in the figure above.
    

**Example 2:**

![](./images/lc_1761_minimum_degree_of_a_connected_trio_in_a_graph_img2.png)
    
    
    **Input:** n = 7, edges = [[1,3],[4,1],[4,3],[2,5],[5,6],[6,7],[7,5],[2,6]]
    **Output:** 0
    **Explanation:** There are exactly three trios:
    1) [1,4,3] with degree 0.
    2) [2,5,6] with degree 2.
    3) [5,6,7] with degree 2.
    

**Constraints:**

  * `2 <= n <= 400`
  * `edges[i].length == 2`
  * `1 <= edges.length <= n * (n-1) / 2`
  * `1 <= u_i, v_i <= n`
  * `u_i != v_i`
  * There are no repeated edges.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1761_MinimumDegreeOfAConnectedTrioInAGraph.java`](./Solution1761_MinimumDegreeOfAConnectedTrioInAGraph.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

\tclass Solution {
    public int minTrioDegree(int n, int[][] edges) {
\t\t// to store edge information
        boolean[][] graph = new boolean[n+1][n+1];
\t\t//to store inDegrees to a node(NOTE: here inDegree and outDegree are same because it is Undirected graph)
        int[] inDegree = new int[n+1];

        for(int[] edge : edges) {
            graph[edge[0]][edge[1]] = true;
            graph[edge[1]][edge[0]] = true;

            inDegree[edge[0]]++;
            inDegree[edge[1]]++;
        }

        int result = Integer.MAX_VALUE;
        for(int i=1; i<=n; i++) {
            for(int j=i+1; j<=n; j++) {
                if(graph[i][j]) {
                    for(int k=j+1; k<=n; k++) {
                        if(graph[i][k] && graph[j][k]) {
                            result = Math.min(result, inDegree[i] + inDegree[j] + inDegree[k] - 6);
                        }
                    }
                }
            }
        }

        return result == Integer.MAX_VALUE ? -1 : result;
    }
\t}

_Explanation source: [original post](https://leetcode.com/problems/minimum-degree-of-a-connected-trio-in-a-graph/solutions/1686998/)_

```java
import java.util.*;

public class Solution1761_MinimumDegreeOfAConnectedTrioInAGraph {
    public int minTrioDegree(int n, int[][] edges) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1761_MinimumDegreeOfAConnectedTrioInAGraphTest.java`](../../../../../../test/java/leetcode/arrays/lc_1761_minimum_degree_of_a_connected_trio_in_a_graph/java/Solution1761_MinimumDegreeOfAConnectedTrioInAGraphTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
