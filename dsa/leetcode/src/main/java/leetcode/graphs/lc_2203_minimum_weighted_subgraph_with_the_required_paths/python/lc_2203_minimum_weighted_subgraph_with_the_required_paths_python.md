[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #2203 — Minimum Weighted Subgraph With the Required Paths (Python)

## 📖 Problem Statement

You are given an integer `n` denoting the number of nodes of a **weighted directed** graph. The nodes are numbered from `0` to `n - 1`.

You are also given a 2D integer array `edges` where `edges[i] = [from_i, to_i, weight_i]` denotes that there exists a **directed** edge from `from_i` to `to_i` with weight `weight_i`.

Lastly, you are given three **distinct** integers `src1`, `src2`, and `dest` denoting three distinct nodes of the graph.

Return _the**minimum weight** of a subgraph of the graph such that it is **possible** to reach_ `dest` _from both_ `src1` _and_ `src2` _via a set of edges of this subgraph_. In case such a subgraph does not exist, return `-1`.

A **subgraph** is a graph whose vertices and edges are subsets of the original graph. The **weight** of a subgraph is the sum of weights of its constituent edges.

**Example 1:**

![](../java/images/lc_2203_minimum_weighted_subgraph_with_the_required_paths_img1.png)
    
    
    **Input:** n = 6, edges = [[0,2,2],[0,5,6],[1,0,3],[1,4,5],[2,1,1],[2,3,3],[2,3,4],[3,4,2],[4,5,1]], src1 = 0, src2 = 1, dest = 5
    **Output:** 9
    **Explanation:**
    The above figure represents the input graph.
    The blue edges represent one of the subgraphs that yield the optimal answer.
    Note that the subgraph [[1,0,3],[0,5,6]] also yields the optimal answer. It is not possible to get a subgraph with less weight satisfying all the constraints.
    

**Example 2:**

![](../java/images/lc_2203_minimum_weighted_subgraph_with_the_required_paths_img2.png)
    
    
    **Input:** n = 3, edges = [[0,1,1],[2,1,1]], src1 = 0, src2 = 1, dest = 2
    **Output:** -1
    **Explanation:**
    The above figure represents the input graph.
    It can be seen that there does not exist any path from node 1 to node 2, hence there are no subgraphs satisfying all the constraints.
    

**Constraints:**

  * `3 <= n <= 10^5`
  * `0 <= edges.length <= 10^5`
  * `edges[i].length == 3`
  * `0 <= from_i, to_i, src1, src2, dest <= n - 1`
  * `from_i != to_i`
  * `src1`, `src2`, and `dest` are pairwise distinct.
  * `1 <= weight[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1_test.py`](../../../../../../test/python/graphs/lc_2203_minimum_weighted_subgraph_with_the_required_paths/Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1_test.py) · [`Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach2_test.py`](../../../../../../test/python/graphs/lc_2203_minimum_weighted_subgraph_with_the_required_paths/Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach2_test.py)

### 🐍 Python 1: Concise Python Solution that takes 5mins   — [`Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1.py`](./Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1.py)

```python
class Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1:
    def minimumWeight(self, n: int, edges: list[list[int]], src1: int, src2: int, dest: int) -> int:
        g1 = defaultdict(list)
        g2 = defaultdict(list)

        for f, t, w in edges:
            g1[f].append((t, w))
            g2[t].append((f, w))

        def helper(s, g):
            heap = [(0, s)]
            dp = {}
            while heap:
                d, u = heapq.heappop(heap)
                if u not in dp:
                    dp[u] = d
                    for v, w in g[u]:
                        heapq.heappush(heap, (d + w, v))

            return dp

        dp1, dp2, dp3 = helper(src1, g1), helper(src2, g1), helper(dest, g2)

        res = [dp1[i] + dp2[i] + dp3[i] for i in range(n) if i in dp1 and i in dp2 and i in dp3]

        return min(res, default=-1)
```

### 🐍 Python 2: Minimum Weighted Subgraph With the Required Paths — Multi-Source Dijkstra & Graph Path Optimization. — [`Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach2.py`](./Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths/solutions/8165736/)_

```python
import numpy as np
from scipy.sparse import csr_matrix
from scipy.sparse.csgraph import dijkstra
from collections import defaultdict


class Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach2:
    def minimumWeight(self, n: int, edges: List[List[int]], src1: int, src2: int, dest: int) -> int:
        if not edges:
            return 0 if src1 == dest and src2 == dest else -1

        # Explicitly deduplicate: keep only the minimum weight for each (u, v) pair
        min_edge = {}
        for u, v, w in edges:
            if (u, v) not in min_edge or w < min_edge[(u, v)]:
                min_edge[(u, v)] = w

        u_raw, v_raw, w_raw = zip(*[(u, v, w) for (u, v), w in min_edge.items()])

        # Forward graph (original directions)
        forward_adj = csr_matrix((w_raw, (u_raw, v_raw)), shape=(n, n))

        # Backward graph (reversed directions, for dijkstra from dest)
        backward_adj = csr_matrix((w_raw, (v_raw, u_raw)), shape=(n, n))

        # Shortest paths from src1, src2 (forward), and dest (backward)
        d1 = dijkstra(forward_adj, directed=True, indices=src1)
        d2 = dijkstra(forward_adj, directed=True, indices=src2)
        d_dest = dijkstra(backward_adj, directed=True, indices=dest)

        # Find node V minimizing d1[V] + d2[V] + d_dest[V]
        total_energy = d1 + d2 + d_dest
        min_weight = np.min(total_energy)

        return int(min_weight) if min_weight < np.inf else -1
```
