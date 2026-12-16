[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2508 — Add Edges to Make Degrees of All Nodes Even (Python)

## 📖 Problem Statement

There is an **undirected** graph consisting of `n` nodes numbered from `1` to `n`. You are given the integer `n` and a **2D** array `edges` where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i`. The graph can be disconnected.

You can add **at most** two additional edges (possibly none) to this graph so that there are no repeated edges and no self-loops.

Return `true` _if it is possible to make the degree of each node in the graph even, otherwise return_`false` _._

The degree of a node is the number of edges connected to it.

**Example 1:**

![](../java/images/lc_2508_add_edges_to_make_degrees_of_all_nodes_even_img1.png)
    
    
    **Input:** n = 5, edges = [[1,2],[2,3],[3,4],[4,2],[1,4],[2,5]]
    **Output:** true
    **Explanation:** The above diagram shows a valid way of adding an edge.
    Every node in the resulting graph is connected to an even number of edges.
    

**Example 2:**

![](../java/images/lc_2508_add_edges_to_make_degrees_of_all_nodes_even_img2.png)
    
    
    **Input:** n = 4, edges = [[1,2],[3,4]]
    **Output:** true
    **Explanation:** The above diagram shows a valid way of adding two edges.

**Example 3:**

![](../java/images/lc_2508_add_edges_to_make_degrees_of_all_nodes_even_img3.png)
    
    
    **Input:** n = 4, edges = [[1,2],[1,3],[1,4]]
    **Output:** false
    **Explanation:** It is not possible to obtain a valid graph with adding at most 2 edges.

**Constraints:**

  * `3 <= n <= 10^5`
  * `2 <= edges.length <= 10^5`
  * `edges[i].length == 2`
  * `1 <= a_i, b_i <= n`
  * `a_i != b_i`
  * There are no repeated edges.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach1_test.py`](../../../../../../test/python/arrays/lc_2508_add_edges_to_make_degrees_of_all_nodes_even/Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach1_test.py) · [`Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach2_test.py`](../../../../../../test/python/arrays/lc_2508_add_edges_to_make_degrees_of_all_nodes_even/Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach2_test.py)

### 🐍 Python 1: A Simple Python Solution to Build Graph Intuition — [`Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach1.py`](./Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach1.py)

#### 📝 Explanation

**Intuition**

For a graph to have all vertices with even degree, the number of odd-degree vertices must be either **0, 2, or 4** (Handshake Lemma).

Since we are allowed to add **at most two edges**, we only need to consider these cases:

* **0 odd vertices** → already valid.
* **2 odd vertices** → try to connect them directly, or connect both through a third vertex.
* **4 odd vertices** → try pairing the four odd vertices into two valid edges.
* Any other number of odd vertices → impossible.

To efficiently check whether an edge already exists, we store all neighbors in a set.

**Approach**

1. Compute the degree of every vertex.
2. Build an adjacency set for constant-time edge existence checks.
3. Collect all vertices with odd degree.
4. Handle cases:

   * **0 odd vertices:** return `True`.
   * **2 odd vertices:**

     * If they are not directly connected, add one edge between them.
     * Otherwise, search for a vertex connected to neither odd vertex and use two edges through it.
   * **4 odd vertices:**

     * Check the three possible pairings:

       * `(a,b)` and `(c,d)`
       * `(a,c)` and `(b,d)`
       * `(a,d)` and `(b,c)`
     * If any pairing can be added without creating duplicate edges, return `True`.
5. Otherwise return `False`.

**Complexity**

* **Time complexity:** `O(n + m)`

  * Building degrees and adjacency sets takes `O(m)`.
  * Finding odd-degree vertices takes `O(n)`.
  * The additional checks are at most `O(n)`.

* **Space complexity:** `O(n + m)`

  * Adjacency sets store all edges.
  * Degree array and odd vertex list require additional linear space.

_Explanation source: [original post](https://leetcode.com/problems/add-edges-to-make-degrees-of-all-nodes-even/solutions/8338202/)_

```python
class Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach1:
    def isPossible(self, n: int, edges: List[List[int]]) -> bool:
        degree=[0]*(n+1)
        all_edges=defaultdict(set)
        for i in range(1,n+1):
            all_edges[i]
        for i in edges:
            degree[i[0]]+=1
            degree[i[1]]+=1
            all_edges[i[0]].add(i[1])
            all_edges[i[1]].add(i[0])
        odd=[]
        for i in range(len(degree)):
            if degree[i]%2==1:
                odd.append(i)
        if len(odd)==0:
            return True
        if len(odd)==2:
            if odd[0] not in all_edges[odd[1]]:
                return True
            for i in all_edges.keys():
                if odd[0] not in all_edges[i] and odd[1] not in all_edges[i]:
                    return True
            return False
        if len(odd)==4:
            if((odd[0] not in all_edges[odd[1]] and odd[2] not in all_edges[odd[3]]) or (odd[0] not in all_edges[odd[2]] and odd[1] not in all_edges[odd[3]]) or (odd[0] not in all_edges[odd[3]] and odd[2] not in all_edges[odd[1]])):
                return True
        return False
```

### 🐍 Python 2: Add Edges to Make Degrees of All Nodes Even (2508Q) — [`Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach2.py`](./Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach2.py)

#### 📝 Explanation

**Intuition**

In any graph, the sum of all node degrees is always even. To make every node's degree even, we only need to focus on the nodes that currently have **odd degree**.

* If no nodes have odd degree → already valid.
* If 2 nodes have odd degree → we need to connect them directly, or via an intermediate node.
* If 4 nodes have odd degree → we need to pair them into two disjoint edges.
* Otherwise (>4 odd nodes) → impossible with at most 2 edges.

This reduces the problem to checking connectivity constraints between a small set of odd-degree nodes.

---

**Approach**

1. **Build adjacency sets**: Use a hash map (or set per node) to quickly check if an edge already exists.
2. **Find odd-degree nodes**: Traverse all nodes and collect those with odd degree.
3. **Check cases**:

   * **0 odd nodes** → return `true`.
   * **2 odd nodes (a, b)** →

     * If `a` and `b` are not directly connected → add edge → return `true`.
     * Else, check if there exists any node `c` that is not connected to both → `(a, c)` and `(b, c)` → return `true`.
   * **4 odd nodes (a, b, c, d)** → check if they can be paired without existing edges (try all 3 pairings).
   * Otherwise → return `false`.

---

**Complexity**

* **Time complexity:**

  * Building adjacency: `O(m)` where `m = edges.length`.
  * Checking odd nodes: `O(n)`.
  * Edge checks: constant-time `O(1)` using sets.
  * Overall: **`O(n + m)`**.

* **Space complexity:**

  * Adjacency list: `O(n + m)`.
  * Odd-degree nodes: at most 4.
  * Overall: **`O(n + m)`**.

---

**Programming Languages**

---

**Result**

This solution correctly determines whether it is possible to add at most two edges so that all nodes in the graph have even degrees.

---

_Explanation source: [original post](https://leetcode.com/problems/add-edges-to-make-degrees-of-all-nodes-even/solutions/7118040/)_

```python
from collections import defaultdict
from typing import List

class Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach2:
    def isPossible(self, n: int, edges: List[List[int]]) -> bool:
        # Build adjacency sets
        g = defaultdict(set)
        for a, b in edges:
            g[a].add(b)
            g[b].add(a)

        # Find nodes with odd degree
        odd_nodes = [i for i in range(1, n + 1) if len(g[i]) % 2 == 1]

        # Case 0: all degrees even
        if len(odd_nodes) == 0:
            return True

        # Case 2: try direct edge or via another node
        if len(odd_nodes) == 2:
            a, b = odd_nodes
            if b not in g[a]:
                return True
            for c in range(1, n + 1):
                if c not in (a, b) and a not in g[c] and b not in g[c]:
                    return True
            return False

        # Case 4: try all pairings
        if len(odd_nodes) == 4:
            a, b, c, d = odd_nodes
            return ((b not in g[a] and d not in g[c]) or
                    (c not in g[a] and d not in g[b]) or
                    (d not in g[a] and c not in g[b]))

        # Otherwise impossible
        return False
```
