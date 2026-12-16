[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1761 — Minimum Degree of a Connected Trio in a Graph (Python)

## 📖 Problem Statement

You are given an undirected graph. You are given an integer `n` which is the number of nodes in the graph and an array `edges`, where each `edges[i] = [u_i, v_i]` indicates that there is an undirected edge between `u_i` and `v_i`.

A **connected trio** is a set of **three** nodes where there is an edge between **every** pair of them.

The **degree of a connected trio** is the number of edges where one endpoint is in the trio, and the other is not.

Return _the**minimum** degree of a connected trio in the graph, or_ `-1` _if the graph has no connected trios._

**Example 1:**

![](../java/images/lc_1761_minimum_degree_of_a_connected_trio_in_a_graph_img1.png)
    
    
    **Input:** n = 6, edges = [[1,2],[1,3],[3,2],[4,1],[5,2],[3,6]]
    **Output:** 3
    **Explanation:** There is exactly one trio, which is [1,2,3]. The edges that form its degree are bolded in the figure above.
    

**Example 2:**

![](../java/images/lc_1761_minimum_degree_of_a_connected_trio_in_a_graph_img2.png)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution1761_MinimumDegreeOfAConnectedTrioInAGraph_test.py`](../../../../../../test/python/arrays/lc_1761_minimum_degree_of_a_connected_trio_in_a_graph/Solution1761_MinimumDegreeOfAConnectedTrioInAGraph_test.py)

### 🐍 Python 1: 🚀 88% Runtime: Optimizing Graph Trios with Matrix Operations 📐 — [`Solution1761_MinimumDegreeOfAConnectedTrioInAGraph.py`](./Solution1761_MinimumDegreeOfAConnectedTrioInAGraph.py)

#### 📝 Explanation

**Intuition**

Most graph problems on LeetCode are solved using standard adjacency lists and nested loops. However, for problems involving cliques or trios, we can achieve massive performance gains by shifting our perspective to **Numerical Linear Algebra**.

By representing the graph as a **Bitmask Adjacency Matrix**, we can use vectorized boolean operations to eliminate slow Python loops and move the computation to the CPU's vector units.

**The Strategy: Vectorized Trio Intersections**

A **Trio** is a clique of size 3 (three nodes where all are connected). To find a trio containing edge $(u, v)$, we simply need to find a third node $w$ that is a neighbor to both $u$ and $v$.

Instead of searching through sets or lists, we treat the adjacency rows as **bit-vectors**:
1. **Bitwise Intersection**: We calculate `adj[u] & adj[v]` to find all common neighbors $w$ in a single vectorized pass.
2. **Boolean Masking**: We use the result as a mask to "pull" the degrees of all $w$ nodes simultaneously: `degrees[common_mask]`.
3. **Vectorized Calculation**: We compute the trio degrees for all possible $w$ nodes in one C-optimized broadcasted operation.

**Why this approach wins**

- **88.46% Runtime**: By avoiding the "Python Tax" (interpreter overhead), we leverage NumPy's internal C-backend.
- **SIMD Efficiency**: Modern CPUs can compare multiple elements of the adjacency rows in a single clock cycle.
- **Clean Formulation**: The code focuses on the mathematical relationship between the nodes rather than pointer-heavy traversal logic.

**Looking Forward**

This result proves that matrix operations aren't just for Data Science—they are a powerful tool for graph optimization. I am currently looking for more ways to replace traditional graph traversals with **Linear Algebra** and **Matrix Operations**. If a problem can be modeled as a system of vectors, the performance rewards are substantial.

_Explanation source: [original post](https://leetcode.com/problems/minimum-degree-of-a-connected-trio-in-a-graph/solutions/7579853/)_

```python
import numpy as np

class Solution1761_MinimumDegreeOfAConnectedTrioInAGraph:
    def minTrioDegree(self, n: int, edges: List[List[int]]) -> int:
        # 1. Memory-Efficient Adjacency Matrix
        # uint8 is used to keep the footprint small for the N x N matrix
        adj = np.zeros((n + 1, n + 1), dtype=np.uint8)
        degrees = np.zeros(n + 1, dtype=int)

        for u, v in edges:
            adj[u, v] = adj[v, u] = 1
            degrees[u] += 1
            degrees[v] += 1

        min_degree = float('inf')

        # 2. Vectorized Trio Search
        # We iterate over edges to ensure we only check nodes that are connected
        for u, v in edges:
            # Create a boolean mask of common neighbors 'w'
            # A common neighbor exists where both adj[u] and adj[v] have a 1
            common_mask = (adj[u] & adj[v]) == 1

            # If any common neighbors exist, calculate degrees in a vectorized batch
            if np.any(common_mask):
                # Pull all degrees of 'w' nodes without a Python loop
                w_degrees = degrees[common_mask]

                # Formula: (deg(u)-2) + (deg(v)-2) + (deg(w)-2)
                # Simplified: deg(u) + deg(v) + deg(w) - 6
                trio_degrees = (degrees[u] + degrees[v] + w_degrees) - 6

                # Update the global minimum using NumPy's optimized min()
                current_min = np.min(trio_degrees)
                if current_min < min_degree:
                    min_degree = current_min

        return int(min_degree) if min_degree != float('inf') else -1
```
