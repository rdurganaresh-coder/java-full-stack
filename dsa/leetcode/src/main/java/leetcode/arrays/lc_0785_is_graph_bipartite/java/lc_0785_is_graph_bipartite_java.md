<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #785 — Is Graph Bipartite?

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Union-Find, Graph Theory, Graph Coloring, Bipartite Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#785** | 🟡 Medium | Depth-First Search, Breadth-First Search, Union-Find, Graph Theory, Graph Coloring, Bipartite Graph | [`Solution0785_IsGraphBipartite_Approach1.java`](./Solution0785_IsGraphBipartite_Approach1.java) · [`Solution0785_IsGraphBipartite_Approach2.java`](./Solution0785_IsGraphBipartite_Approach2.java) | [Open Problem](https://leetcode.com/problems/is-graph-bipartite/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an **undirected** graph with `n` nodes, where each node is numbered between `0` and `n - 1`. You are given a 2D array `graph`, where `graph[u]` is an array of nodes that node `u` is adjacent to. More formally, for each `v` in `graph[u]`, there is an undirected edge between node `u` and node `v`. The graph has the following properties:

  * There are no self-edges (`graph[u]` does not contain `u`).
  * There are no parallel edges (`graph[u]` does not contain duplicate values).
  * If `v` is in `graph[u]`, then `u` is in `graph[v]` (the graph is undirected).
  * The graph may not be connected, meaning there may be two nodes `u` and `v` such that there is no path between them.



A graph is **bipartite** if the nodes can be partitioned into two independent sets `A` and `B` such that **every** edge in the graph connects a node in set `A` and a node in set `B`.

Return `true` _if and only if it is**bipartite**_.

**Example 1:**

![](./images/lc_0785_is_graph_bipartite_img1.jpg)
    
    
    **Input:** graph = [[1,2,3],[0,2],[0,1,3],[0,2]]
    **Output:** false
    **Explanation:** There is no way to partition the nodes into two independent sets such that every edge connects a node in one and a node in the other.

**Example 2:**

![](./images/lc_0785_is_graph_bipartite_img2.jpg)
    
    
    **Input:** graph = [[1,3],[0,2],[1,3],[0,2]]
    **Output:** true
    **Explanation:** We can partition the nodes into two sets: {0, 2} and {1, 3}.

**Constraints:**

  * `graph.length == n`
  * `1 <= n <= 100`
  * `0 <= graph[u].length < n`
  * `0 <= graph[u][i] <= n - 1`
  * `graph[u]` does not contain `u`.
  * All the values of `graph[u]` are **unique**.
  * If `graph[u]` contains `v`, then `graph[v]` contains `u`.

---

## ☕ Java Solutions

### 💡 Approach 1: ⚖️Beat 100%☕Simplest!!🎨Color the Graph Like a Pro🎨 — [`Solution0785_IsGraphBipartite_Approach1.java`](./Solution0785_IsGraphBipartite_Approach1.java)

#### 📝 Explanation

**⚖️Beat 100% Clean Bipartite Checker! 🎨Color the Graph Like a Pro🎨 | DFS Edition 🚀🔥**

---

**🧠 Intuition**

A **bipartite graph** is one that can be colored using just **2 colors** 🟥🟦
in such a way that **no two adjacent nodes** share the same color.
So basically, we’re checking if we can split the graph into **2 groups** without conflicts 🤝.

---

**🪜 Approach (DFS Coloring Method) 🎨**

1. We use a **color array** initialized with `-1` for all nodes (meaning unvisited).
2. Start DFS from each unvisited node and try coloring it with 0 or 1.
3. During DFS:
   - If the neighbor is uncolored → recursively color it with opposite color.
   - If the neighbor has the same color → ❌ Not bipartite.
4. If we succeed in coloring the entire graph without conflicts → ✅ Bipartite!

---

**🔍 Visualization**

---

**📊 Complexity**

- **Time Complexity:** $$O(V + E)$$
  Every node and edge is visited once in DFS.

- **Space Complexity:** $$O(V)$$
  For the color array and recursive stack.

---

**🐍Code**

---

**🎨 Memory Trick**

> Think of **Coloring Games** from childhood 🎨
> You and your rival friends can’t wear the same color on the team 😅
> Split them into 2 fair groups ➡️ **Bipartite Graph!** ✅

---

**"If you're not solving Word Ladder like this, you're wasting time! ⏰🔥"**

---
**🧡Jay Shree Ram!! Happy Learnings!!**

_Explanation source: [original post](https://leetcode.com/problems/is-graph-bipartite/solutions/6906965/)_

```java
import java.util.*;

public class Solution0785_IsGraphBipartite_Approach1 {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);

        for (int i = 0; i < n; i++) {
            if (color[i] == -1 && !dfs(i, 0, color, graph)) {
                return false;
            }
        }
        return true;
    }

    private boolean dfs(int node, int c, int[] color, int[][] graph) {
        color[node] = c;
        for (int neighbor : graph[node]) {
            if (color[neighbor] == -1) {
                if (!dfs(neighbor, 1 - c, color, graph)) return false;
            } else if (color[neighbor] == color[node]) {
                return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0785_IsGraphBipartite_Approach2.java`](./Solution0785_IsGraphBipartite_Approach2.java)

```java
import java.util.*;

public class Solution0785_IsGraphBipartite_Approach2 {
    public boolean isBipartite(int[][] graph) {
        int[] color = new int[graph.length]; // 1 for one color , -1 for second color and 0 for not visited.

        for(int i = 0; i < graph.length; i++){
            if(color[i] != 0){
                continue;
            }

            Queue<Integer> q = new LinkedList<>();
            q.add(i);
            color[i] = 1;

            while(!q.isEmpty()){
                int curr = q.poll();

                for(int n : graph[curr]){
                    if(color[n] == 0){
                        color[n] = -1 * color[curr];
                        q.add(n);
                    }
                    if(color[n] == color[curr])
                        return false;
                }
            }
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0785_IsGraphBipartite_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0785_is_graph_bipartite/java/Solution0785_IsGraphBipartite_Approach1Test.java)
- [`Solution0785_IsGraphBipartite_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0785_is_graph_bipartite/java/Solution0785_IsGraphBipartite_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
