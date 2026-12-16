[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #785 — Is Graph Bipartite? (Python)

## 📖 Problem Statement

There is an **undirected** graph with `n` nodes, where each node is numbered between `0` and `n - 1`. You are given a 2D array `graph`, where `graph[u]` is an array of nodes that node `u` is adjacent to. More formally, for each `v` in `graph[u]`, there is an undirected edge between node `u` and node `v`. The graph has the following properties:

  * There are no self-edges (`graph[u]` does not contain `u`).
  * There are no parallel edges (`graph[u]` does not contain duplicate values).
  * If `v` is in `graph[u]`, then `u` is in `graph[v]` (the graph is undirected).
  * The graph may not be connected, meaning there may be two nodes `u` and `v` such that there is no path between them.



A graph is **bipartite** if the nodes can be partitioned into two independent sets `A` and `B` such that **every** edge in the graph connects a node in set `A` and a node in set `B`.

Return `true` _if and only if it is**bipartite**_.

**Example 1:**

![](../java/images/lc_0785_is_graph_bipartite_img1.jpg)
    
    
    **Input:** graph = [[1,2,3],[0,2],[0,1,3],[0,2]]
    **Output:** false
    **Explanation:** There is no way to partition the nodes into two independent sets such that every edge connects a node in one and a node in the other.

**Example 2:**

![](../java/images/lc_0785_is_graph_bipartite_img2.jpg)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution0785_IsGraphBipartite_Approach1_test.py`](../../../../../../test/python/arrays/lc_0785_is_graph_bipartite/Solution0785_IsGraphBipartite_Approach1_test.py) · [`Solution0785_IsGraphBipartite_Approach2_test.py`](../../../../../../test/python/arrays/lc_0785_is_graph_bipartite/Solution0785_IsGraphBipartite_Approach2_test.py)

### 🐍 Python 1: ⚖️Beat 100%☕Simplest!!🎨Color the Graph Like a Pro🎨 — [`Solution0785_IsGraphBipartite_Approach1.py`](./Solution0785_IsGraphBipartite_Approach1.py)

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

```python
from typing import List
class Solution0785_IsGraphBipartite_Approach1:
    def isBipartite(self, graph: List[List[int]]) -> bool:
        n = len(graph)
        color = [-1] * n

        def dfs(node: int, c: int) -> bool:
            color[node] = c
            for nei in graph[node]:
                if color[nei] == -1:
                    if not dfs(nei, 1 - c):
                        return False
                elif color[nei] == color[node]:
                    return False
            return True

        for i in range(n):
            if color[i] == -1:
                if not dfs(i, 0):
                    return False
        return True
```

### 🐍 Python 2: NeetCode Python — [`Solution0785_IsGraphBipartite_Approach2.py`](./Solution0785_IsGraphBipartite_Approach2.py)

```python
class Solution0785_IsGraphBipartite_Approach2:

    def isBipartiteBFS(self, graph: List[List[int]]) -> bool:

        colors = [-1] * len(graph)

        

        for i in range(len(graph)):

            if colors[i] == -1:

                q = deque([i])

                colors[i] = 0

                

                while q:

                    node = q.popleft()

                    

                    for nbh in graph[node]:

                        if colors[nbh] == -1:

                            colors[nbh] = 1 - colors[node]

                            q.append(nbh)

                        elif colors[nbh] == colors[node]:

                            return False  

        

        return True



    def isBipartiteDFS(self, graph: List[List[int]]) -> bool:

        colors = [-1] * len(graph)



        def dfs(node, c):

            colors[node] = c

            

            for nbh in graph[node]:

                if colors[nbh] == -1:

                    if not dfs(nbh, 1 - c):

                        return False

                elif colors[nbh] == colors[node]:

                    return False

            

            return True



        for i in range(len(graph)):

            if colors[i] == -1:

                if not dfs(i, 0):

                    return False

        

        return True
```
