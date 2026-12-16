<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #323 — Number of Connected Components in an Undirected Graph

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#323** | 🟡 Medium | Depth-First Search, Breadth-First Search, Union-Find, Graph Theory | [`Solution0323_NumberOfConnectedComponentsInAnUndirectedGraph.java`](./Solution0323_NumberOfConnectedComponentsInAnUndirectedGraph.java) | [Open Problem](https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/)._

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0323_NumberOfConnectedComponentsInAnUndirectedGraph.java`](./Solution0323_NumberOfConnectedComponentsInAnUndirectedGraph.java)

```java
import java.util.*;

public class Solution0323_NumberOfConnectedComponentsInAnUndirectedGraph {

    private int[] parent;
    private int[] rank;

    public int countComponents(int n, int[][] edges) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }

        int result = n;
        for (int i = 0; i < edges.length; i++) {
            if (union(edges[i][0], edges[i][1]) == 1) {
                result--;
            }
        }

        return result;
    }

    private int find(int node) {
        int result = node;

        while (parent[result] != result) {
            parent[result] = parent[parent[result]];
            result = parent[result];
        }

        return result;
    }

    private int union(int n1, int n2) {
        int p1 = this.find(n1);
        int p2 = this.find(n2);

        if (p1 == p2) {
            return 0;
        }

        if (rank[p2] > rank[p1]) {
            parent[p1] = p2;
            rank[p2] += rank[p1];
        } else {
            parent[p2] = p1;
            rank[p1] += rank[p2];
        }

        return 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0323_NumberOfConnectedComponentsInAnUndirectedGraphTest.java`](../../../../../../test/java/leetcode/arrays/lc_0323_number_of_connected_components_in_an_undirected_graph/java/Solution0323_NumberOfConnectedComponentsInAnUndirectedGraphTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
