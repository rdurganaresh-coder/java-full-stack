[← Back to Trees & Tries](../../README.md)

# 🧩 #3559 — Number of Ways to Assign Edge Weights II (Python)

## 📖 Problem Statement

There is an undirected tree with `n` nodes labeled from 1 to `n`, rooted at node 1. The tree is represented by a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i]` indicates that there is an edge between nodes `u_i` and `v_i`.

Initially, all edges have a weight of 0. You must assign each edge a weight of either **1** or **2**.

The **cost** of a path between any two nodes `u` and `v` is the total weight of all edges in the path connecting them.

You are given a 2D integer array `queries`. For each `queries[i] = [u_i, v_i]`, determine the number of ways to assign weights to edges **in the path** such that the cost of the path between `u_i` and `v_i` is **odd**.

Return an array `answer`, where `answer[i]` is the number of valid assignments for `queries[i]`.

Since the answer may be large, apply **modulo** `10^9 + 7` to each `answer[i]`.

**Note:** For each query, disregard all edges **not** in the path between node `u_i` and `v_i`.

**Example 1:**

![](../java/images/lc_3559_number_of_ways_to_assign_edge_weights_ii_img1.png)

**Input:** edges = [[1,2]], queries = [[1,1],[1,2]]

**Output:** [0,1]

**Explanation:**

  * Query `[1,1]`: The path from Node 1 to itself consists of no edges, so the cost is 0. Thus, the number of valid assignments is 0.
  * Query `[1,2]`: The path from Node 1 to Node 2 consists of one edge (`1 → 2`). Assigning weight 1 makes the cost odd, while 2 makes it even. Thus, the number of valid assignments is 1.



**Example 2:**

![](../java/images/lc_3559_number_of_ways_to_assign_edge_weights_ii_img2.png)

**Input:** edges = [[1,2],[1,3],[3,4],[3,5]], queries = [[1,4],[3,4],[2,5]]

**Output:** [2,1,4]

**Explanation:**

  * Query `[1,4]`: The path from Node 1 to Node 4 consists of two edges (`1 → 3` and `3 → 4`). Assigning weights (1,2) or (2,1) results in an odd cost. Thus, the number of valid assignments is 2.
  * Query `[3,4]`: The path from Node 3 to Node 4 consists of one edge (`3 → 4`). Assigning weight 1 makes the cost odd, while 2 makes it even. Thus, the number of valid assignments is 1.
  * Query `[2,5]`: The path from Node 2 to Node 5 consists of three edges (`2 → 1, 1 → 3`, and `3 → 5`). Assigning (1,2,2), (2,1,2), (2,2,1), or (1,1,1) makes the cost odd. Thus, the number of valid assignments is 4.



**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i] == [u_i, v_i]`
  * `1 <= queries.length <= 10^5`
  * `queries[i] == [u_i, v_i]`
  * `1 <= u_i, v_i <= n`
  * `edges` represents a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1_test.py`](../../../../../../test/python/trees/lc_3559_number_of_ways_to_assign_edge_weights_ii/Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1_test.py) · [`Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach2_test.py`](../../../../../../test/python/trees/lc_3559_number_of_ways_to_assign_edge_weights_ii/Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach2_test.py) · [`Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach3_test.py`](../../../../../../test/python/trees/lc_3559_number_of_ways_to_assign_edge_weights_ii/Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1.py`](./Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1.py)

```python
import math
from typing import List


class LCA:
    def __init__(self, edges: List[List[int]], root: int = 1):
        self.n = len(edges) + 1
        self.m = int(math.log2(self.n)) + 2
        self.e = [[] for _ in range(self.n + 1)]
        self.d = [0] * (self.n + 1)
        self.f = [[0] * self.m for _ in range(self.n + 1)]

        for u, v in edges:
            self.e[u].append(v)
            self.e[v].append(u)

        self.dfs(root, 0)

        for i in range(1, self.m):
            for x in range(1, self.n + 1):
                self.f[x][i] = self.f[self.f[x][i - 1]][i - 1]

    def dfs(self, x: int, fa: int):
        self.f[x][0] = fa
        for y in self.e[x]:
            if y == fa:
                continue
            self.d[y] = self.d[x] + 1
            self.dfs(y, x)

    def lca(self, x: int, y: int) -> int:
        if self.d[x] > self.d[y]:
            x, y = y, x

        # raise y to the same depth as x
        diff = self.d[y] - self.d[x]
        for i in range(self.m - 1, -1, -1):
            if diff & (1 << i):
                y = self.f[y][i]

        if x == y:
            return x

        for i in range(self.m - 1, -1, -1):
            if self.f[x][i] != self.f[y][i]:
                x = self.f[x][i]
                y = self.f[y][i]

        return self.f[x][0]

    def dis(self, x: int, y: int) -> int:
        return self.d[x] + self.d[y] - self.d[self.lca(x, y)] * 2


MOD = 10**9 + 7
N = 100010
p2 = [0] * N


def init():
    p2[0] = 1
    for i in range(1, N):
        p2[i] = p2[i - 1] * 2 % MOD


init()


class Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach1:
    def assignEdgeWeights(
        self, edges: List[List[int]], queries: List[List[int]]
    ) -> List[int]:
        lca = LCA(edges, 1)
        m = len(queries)
        res = [0] * m

        for i in range(m):
            x, y = queries[i][0], queries[i][1]
            if x != y:
                res[i] = p2[lca.dis(x, y) - 1]

        return res
```

### 🐍 Python 2: From Markov Random Fields to Vectorized Jumps: A Real-World Production Approach — [`Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach2.py`](./Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach2.py)

#### 📝 Explanation

**Intuition: The Graphical Model View**

At first glance, this problem looks like a grueling tree traversal challenge for every single query. However, because the graph is a valid tree with no cycles, it perfectly satisfies the properties of a **Tree-Structured Markov Random Field (MRF)**.

In a tree MRF, any two disjoint paths are conditionally independent given the nodes separating them. Because the problem states we must disregard all edges not in the path, the entire global state space for a query $(u, v)$ instantly collapses down to a single isolated chain of length $L$.

Furthermore, parity physics simplifies the combinatorics: an edge weight of 2 is $0 \pmod 2$ (it changes nothing), while a weight of 1 is $1 \pmod 2$. To get an odd sum, we simply need to choose an odd number of edges along our path to be assigned a weight of 1. By combinatorial identity, the number of ways to pick an odd subset from a path of length $L$ is always exactly:

$$2^{L-1} \pmod{10^9 + 7}$$

**The Architecture: Competitive Programming vs. Real-World Engineering**

To pass this problem efficiently, we need the path length $L$ for $10^5$ queries. The standard approach is Binary Lifting to find the Lowest Common Ancestor (LCA) in $O(\log n)$ time.

However, this solution goes a step further by balancing LeetCode's constraints with robust, production-grade software engineering tactics:
1. **Iterative BFS over Recursive DFS**: Recursive DFS is clean but dangerous. A skewed, straight-line tree of $10^5$ nodes will completely shatter Python's recursion stack. We use an iterative collections.deque BFS to process tree depths linearly on the heap, ensuring $100\%$ uptime.
2. **The LeetCode Memory Paradox (64% Efficiency)**: You might notice this solution scores around the 64th percentile for memory efficiency on LeetCode. Why? Because we convert our structural arrays into NumPy matrices to vectorize the query phase.

In a real production microservice, packing data into raw, contiguous C-arrays allows the CPU to utilize **SIMD (Single Instruction, Multiple Data)** hardware instructions to batch-lift all $10^5$ query pairs simultaneously in exactly 18 parallel iterations. On an online judge, creating these NumPy objects costs a bit of memory overhead—but in the real world, it prevents garbage collection thrashing and scales flawlessly to millions of streams.

**Complexity**

- **Time complexity**: **Graph Precomputation**: $O(n \log n)$ to structurally fill out the binary lifting lookup grid via sequential iteration.
-- **Query Processing Matrix**: $O(q \log n)$ executed in highly parallelized, vector-masked loops utilizing fast C-libraries under the hood.
-- **Total Time**: $O((n + q) \log n)$—optimized to avoid Python loop interpreter churn.

- **Space complexity**: $O(n \log n)$ to maintain the lifting table, dropping into the 64% memory efficiency bracket due to NumPy primitive scaling array allocations.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-ii/solutions/8328742/)_

```python
import numpy as np
import collections
import sys

class Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach2:
    def assignEdgeWeights(self, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        n = len(edges) + 1
        MOD = 10**9 + 7
        LOG_N = 18 

        # 1. Ultra-fast flat list adjacency structure
        adj = [[] for _ in range(n + 1)]
        for u, v in edges:
            adj[u].append(v); adj[v].append(u)

        up = [[0] * LOG_N for _ in range(n + 2)]
        depth = [0] * (n + 2)

        # 2. Iterative BFS Queue (Replaces slow recursion)
        # Element format: (current_node, parent_node, current_depth)
        queue = collections.deque([(1, 0, 0)])
        visited = [False] * (n + 1)
        visited[1] = True

        while queue:
            node, parent, d = queue.popleft()
            depth[node] = d
            up[node][0] = parent

            for neighbor in adj[node]:
                if not visited[neighbor]:
                    visited[neighbor] = True
                    queue.append((neighbor, node, d + 1))

        # 3. Compute Binary Lifting Matrix 
        for j in range(1, LOG_N):
            for i in range(1, n + 1):
                prev = up[i][j-1]
                up[i][j] = up[prev][j-1] if prev != 0 else 0

        # =========================================================================
        # VECTORIZED VECTOR MATRIX PROCESSING
        # =========================================================================
        depth_np = np.array(depth, dtype=np.int32)
        up_np = np.array(up, dtype=np.int32)
        queries_np = np.array(queries, dtype=np.int32)

        u, v = queries_np[:, 0], queries_np[:, 1]
        orig_u, orig_v = u.copy(), v.copy()

        # Step A: Leveling
        swap_mask = depth_np[u] < depth_np[v]
        u[swap_mask], v[swap_mask] = v[swap_mask], u[swap_mask]

        diff = depth_np[u] - depth_np[v]
        for j in range(LOG_N):
            jump_mask = (diff >> j) & 1 == 1
            u[jump_mask] = up_np[u[jump_mask], j]

        # Step B: Climbing
        for j in range(LOG_N - 1, -1, -1):
            jump_mask = (u != v) & (up_np[u, j] != up_np[v, j])
            u[jump_mask] = up_np[u[jump_mask], j]
            v[jump_mask] = up_np[v[jump_mask], j]

        lca = u.copy()
        not_equal_mask = (u != v)
        lca[not_equal_mask] = up_np[u[not_equal_mask], 0]

        # Step C: Combinatorial Parity math
        path_lengths = depth_np[orig_u] + depth_np[orig_v] - 2 * depth_np[lca]

        # Optimized lookup approach: precompute powers array using NumPy vectorization
        pow2 = np.zeros(n + 2, dtype=np.int64)
        pow2[0] = 1
        for i in range(1, n + 2):
            pow2[i] = (pow2[i-1] * 2) % MOD

        # Direct NumPy index extraction (Avoids slower element-by-element lambda maps)
        ans = np.where(path_lengths == 0, 0, pow2[(path_lengths - 1).astype(np.int32)])

        return ans.tolist()
```

### 🐍 Python 3: solved using lowest common ancestor with binary uplifitng + dfs | video solution available — [`Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach3.py`](./Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach3.py)

#### 📝 Explanation

**Intuition**

steps:
1. suppose we have k edges between two nodes u and v and when we assign edge weights either 1 or 2 to the edges then we have total 2^k possibilities to assign weights.
for example:
k=3
possibilities: {111,112,121,122,211,212,221,222}
and we can see out of these 2^k = 8 possibilities we have 4 having odd sum and 4 having even sum.
so out of 2^k we have  only 2^k/2 having odd sum.
2. so now our problem has been reduced to find the number of edges between two nodes.
- so for that we first find the depth of each node, where depth(x) = number of edges from root node to node x
-

- so we get, **edges(u,v) = depth[u] + depth[v] - 2*depth[ca]** where ca is the lowest common ancestor
3. now to find the edges we need to find the LCA of u and v
4. so to find that we use binary lifting,
Define: up[node][j] = the 2^j-th ancestor of node.
   Examples:
   up[node][0] = parent
   up[node][1] = 2nd ancestor
   up[node][2] = 4th ancestor
   up[node][3] = 8th ancestor
5. Run a DFS from the root to compute:
- depth[node]
- up[node][0] (immediate parent)
6. next we build the remaining binary lifting table using:
up[node][j] = up[ up[node][j-1] ][j-1]
Since: 2^j = 2^(j-1) + 2^(j-1)
7. To find LCA(u, v), first ensure that u is the deeper node.
- diff = depth[u] - depth[v] (difference in levels)
so now first we bring both nodes at same level, so we move u upward by diff levels using the binary representation of diff.
- For every set bit j in diff: u = up[u][j]. After this step, both nodes are at the same depth.
- If u == v, then we have already found the LCA.
- Otherwise, starting from the largest power of two and moving downward.
if up[u][j] != up[v][j] then move both nodes upward:
u = up[u][j]
v = up[v][j]
- After the above loop, u and v become immediate children of the LCA.
- Therefore LCA = up[u][0]
8. once we get LCA, we use **edges(u,v) = depth[u] + depth[v] - 2*depth[ca]** and then
- if edges(u,v) = 0 return 0
- else return 2^(k-1)

**Complexity**

- Building Binary Lifting table: O(nlogn)
- LCA computation: O(logn)
- Distance calculation: O(1)
- Power calculation: O(logn)
So each query costs: O(logn)
Total: O((n+q) logn) if we have q queries

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-ii/solutions/8328809/)_

```python
class Solution3559_NumberOfWaysToAssignEdgeWeightsIi_Approach3:
    MOD = 10**9 + 7

    def modPow(self, a, b):
        ans = 1

        while b > 0:
            if b & 1:
                ans = (ans * a) % self.MOD

            a = (a * a) % self.MOD
            b >>= 1

        return ans

    def dfs(self, node, parent):
        self.up[node][0] = parent

        for j in range(1, self.LOG):
            self.up[node][j] = self.up[self.up[node][j - 1]][j - 1]

        for neighbour in self.adj[node]:
            if neighbour == parent:
                continue

            self.depth[neighbour] = self.depth[node] + 1
            self.dfs(neighbour, node)

    def lca(self, u, v):
        if self.depth[u] < self.depth[v]:
            u, v = v, u

        diff = self.depth[u] - self.depth[v]

        for j in range(self.LOG - 1, -1, -1):
            if diff & (1 << j):
                u = self.up[u][j]

        if u == v:
            return u

        for j in range(self.LOG - 1, -1, -1):
            if self.up[u][j] != self.up[v][j]:
                u = self.up[u][j]
                v = self.up[v][j]

        return self.up[u][0]

    def assignEdgeWeights(self, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        n = len(edges) + 1

        self.LOG = 1
        while (1 << self.LOG) <= n:
            self.LOG += 1

        self.adj = [[] for _ in range(n + 1)]

        for u, v in edges:
            self.adj[u].append(v)
            self.adj[v].append(u)

        self.depth = [0] * (n + 1)
        self.up = [[0] * self.LOG for _ in range(n + 1)]

        self.dfs(1, 0)

        ans = []

        for u, v in queries:
            L = self.lca(u, v)

            dist = self.depth[u] + self.depth[v] - 2 * self.depth[L]

            if dist == 0:
                ans.append(0)
            else:
                ans.append(self.modPow(2, dist - 1))

        return ans
```
