[← Back to Trees & Tries](../../README.md)

# 🧩 #3558 — Number of Ways to Assign Edge Weights I (Python)

## 📖 Problem Statement

There is an undirected tree with `n` nodes labeled from 1 to `n`, rooted at node 1. The tree is represented by a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i]` indicates that there is an edge between nodes `u_i` and `v_i`.

Initially, all edges have a weight of 0. You must assign each edge a weight of either **1** or **2**.

The **cost** of a path between any two nodes `u` and `v` is the total weight of all edges in the path connecting them.

Select any one node `x` at the **maximum** depth. Return the number of ways to assign edge weights in the path from node 1 to `x` such that its total cost is **odd**.

Since the answer may be large, return it **modulo** `10^9 + 7`.

**Note:** Ignore all edges **not** in the path from node 1 to `x`.

**Example 1:**

![](../java/images/lc_3558_number_of_ways_to_assign_edge_weights_i_img1.png)

**Input:** edges = [[1,2]]

**Output:** 1

**Explanation:**

  * The path from Node 1 to Node 2 consists of one edge (`1 → 2`).
  * Assigning weight 1 makes the cost odd, while 2 makes it even. Thus, the number of valid assignments is 1.



**Example 2:**

![](../java/images/lc_3558_number_of_ways_to_assign_edge_weights_i_img2.png)

**Input:** edges = [[1,2],[1,3],[3,4],[3,5]]

**Output:** 2

**Explanation:**

  * The maximum depth is 2, with nodes 4 and 5 at the same depth. Either node can be selected for processing.
  * For example, the path from Node 1 to Node 4 consists of two edges (`1 → 3` and `3 → 4`).
  * Assigning weights (1,2) or (2,1) results in an odd cost. Thus, the number of valid assignments is 2.



**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i] == [u_i, v_i]`
  * `1 <= u_i, v_i <= n`
  * `edges` represents a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1_test.py`](../../../../../../test/python/trees/lc_3558_number_of_ways_to_assign_edge_weights_i/Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1_test.py) · [`Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach2_test.py`](../../../../../../test/python/trees/lc_3558_number_of_ways_to_assign_edge_weights_i/Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach2_test.py) · [`Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach3_test.py`](../../../../../../test/python/trees/lc_3558_number_of_ways_to_assign_edge_weights_i/Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1.py`](./Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1.py)

```python
class Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1:
    MOD = 10**9 + 7

    def dfs(self, g: list, x: int, f: int) -> int:
        max_dep = 0
        for y in g[x]:
            if y == f:
                continue
            max_dep = max(max_dep, self.dfs(g, y, x) + 1)
        return max_dep

    def assignEdgeWeights(self, edges: List[List[int]]) -> int:
        n = len(edges) + 1
        g = [[] for _ in range(n + 1)]
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)
        max_dep = self.dfs(g, 1, 0)
        return pow(2, max_dep - 1, self.MOD)
```

### 🐍 Python 2: Number of Ways to Assign Edge Weights I | DFS Math | Beats 100% — [`Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach2.py`](./Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach2.py)

#### 📝 Explanation

**Intuition: The Parity Rule**

The objective is to assign weights of $1$ or $2$ to the edges of a path such that the total sum of the path is an odd number.

Adding $2$ to an integer does not change its parity. Therefore, edges assigned a weight of $2$ do not affect the final constraint.

To ensure the final sum is odd, we must select an odd number of edges to be assigned a weight of $1$.

---

Let the maximum depth from node $1$ be $k$, so the chosen root-to-deepest path contains $k$ edges.

Each edge can be assigned:

* $1$ (odd), $2$ (even)

The path cost is odd iff an odd number of edges receive weight $1$.

Among all $2^k$ assignments, exactly half have odd parity and half have even parity. Therefore, the number of valid assignments is:

$$
\begin{aligned}
\frac{2^k}{2}=2^{k-1}
\end{aligned}
$$

So the problem reduces to finding the maximum depth of the tree.

---

<div align = center >

</div>

**Complexity Analysis**

* **Time Complexity:** $O(n)$ — Depth-first search traverses each node exactly once, dominating the $O(\log n)$ fast exponentiation step.
* **Space Complexity:** $O(n)$ — Adjacency list and worst-case recursion stack size match the number of nodes.

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-i/solutions/8326725/)_

```python
class Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach2:
    def assignEdgeWeights(self, edges: List[List[int]]) -> int:
        mod = 1_000_000_007
        n = len(edges) + 1
        graph = [[] for _ in range(n + 1)]
        for u, v in edges:
            graph[u].append(v)
            graph[v].append(u)

        def dfs(node: int, prev: int) -> int:
            d = 0
            for c in graph[node]:
                if c != prev:
                    d = max(d, dfs(c, node) + 1)
            return d

        return pow(2, dfs(1, 0) - 1, mod)
```

### 🐍 Python 3: Python3 || bfs, math  || T/S: 99% / 97% — [`Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach3.py`](./Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach3.py)

#### 📝 Explanation

The solution is determined completely by the maximum depth *d* of the tree rooted at node 1.

Specifically, it's the count of sequences of ones and two of length *d* with an odd number of ones. Because the total count of sequences of ones and twos is 2^*d*, and half such sequences have an odd count of ones(proof left to the interested reader), the solution we seek is 2^(*d* -1).

[https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-i/submissions/1741072407/](https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-i/submissions/1741072407/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ `len(edges)`.

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-i/solutions/6777467/)_

```python
class Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach3:
    def assignEdgeWeights(self, edges: List[List[int]]) -> int:

        g = [[]for _ in range(len(edges)+2)]
        depth, curLevel =  -1, [1] 

        for u, v in edges:
            if u > v: u, v = v, u
            g[u].append(v)

        while curLevel:
            depth +=1
            nxtLevel = list(chain(*map(lambda x: g[x], curLevel)))
            curLevel = nxtLevel

        return pow(2, depth - 1, 1_000_000_007)
```
