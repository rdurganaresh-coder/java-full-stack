[← Back to Trees & Tries](../../README.md)

# 🧩 #3553 — Minimum Weighted Subgraph With the Required Paths II (Python)

## 📖 Problem Statement

You are given an **undirected weighted** tree with `n` nodes, numbered from `0` to `n - 1`. It is represented by a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i, w_i]` indicates that there is an edge between nodes `u_i` and `v_i` with weight `w_i`.​

Additionally, you are given a 2D integer array `queries`, where `queries[j] = [src1_j, src2_j, dest_j]`.

Return an array `answer` of length equal to `queries.length`, where `answer[j]` is the **minimum total weight** of a subtree such that it is possible to reach `dest_j` from both `src1_j` and `src2_j` using edges in this subtree.

A **subtree** here is any connected subset of nodes and edges of the original tree forming a valid tree.

**Example 1:**

**Input:** edges = [[0,1,2],[1,2,3],[1,3,5],[1,4,4],[2,5,6]], queries = [[2,3,4],[0,2,5]]

**Output:** [12,11]

**Explanation:**

The blue edges represent one of the subtrees that yield the optimal answer.

![](../java/images/lc_3553_minimum_weighted_subgraph_with_the_required_paths_ii_img1.jpg)

  * `answer[0]`: The total weight of the selected subtree that ensures a path from `src1 = 2` and `src2 = 3` to `dest = 4` is `3 + 5 + 4 = 12`.

  * `answer[1]`: The total weight of the selected subtree that ensures a path from `src1 = 0` and `src2 = 2` to `dest = 5` is `2 + 3 + 6 = 11`.




**Example 2:**

**Input:** edges = [[1,0,8],[0,2,7]], queries = [[0,1,2]]

**Output:** [15]

**Explanation:**

![](../java/images/lc_3553_minimum_weighted_subgraph_with_the_required_paths_ii_img2.jpg)

  * `answer[0]`: The total weight of the selected subtree that ensures a path from `src1 = 0` and `src2 = 1` to `dest = 2` is `8 + 7 = 15`.



**Constraints:**

  * `3 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 3`
  * `0 <= u_i, v_i < n`
  * `1 <= w_i <= 10^4`
  * `1 <= queries.length <= 10^5`
  * `queries[j].length == 3`
  * `0 <= src1_j, src2_j, dest_j < n`
  * `src1_j`, `src2_j`, and `dest_j` are pairwise distinct.
  * The input is generated such that `edges` represents a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1_test.py`](../../../../../../test/python/trees/lc_3553_minimum_weighted_subgraph_with_the_required_paths_ii/Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1_test.py) · [`Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach2_test.py`](../../../../../../test/python/trees/lc_3553_minimum_weighted_subgraph_with_the_required_paths_ii/Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach2_test.py) · [`Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3_test.py`](../../../../../../test/python/trees/lc_3553_minimum_weighted_subgraph_with_the_required_paths_ii/Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3_test.py)

### 🐍 Python 1: O(n+m) solution: Tarjan's offline LCA — [`Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1.py`](./Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1.py)

#### 📝 Explanation

**Approach**

It can be easily shown that for vertices `a, b, c` of a tree the size of the minimal subtree containing all 3 of them is `(dist(a, b) + dist(b, c) + dist(c, a)) / 2`, because these 3 shortest paths would cover the subtree twice.

Let's root the tree at `0` (or any other vertex), let `dist[a]` be the distance from `a` to the root, and let `lca(a, b)` be the lowest common ancestor of `a` and `b`. It can be similarly shown that

`dist(a, b) = dist[a] + dist[b] - 2 * dist[lca(a, b)]`,

so the answer to the query `(a, b, c)` will become

`dist[a] + dist[b] + dist[c] - dist[lca(a, b)] - dist[lca(b, c)] - dist[lca(c, a)]`.

Because we know the queries in advance, we can calculate all the common ancestors and the answer in a single DFS pass using [Tarjan's offline LCA algorithm](https://cp-algorithms.com/graph/lca_tarjan.html) based on Disjoint Set Union.

We will add `dist[a]` to all the relevant answers when we visit `a` and we will subtract `dist[lca(a, b)]` when we determine `lca(a, b)`, i.e. when we visit the last one of the each pair of vertices.

**Complexity**

When we aggregate all DSU operations together, we will get $n$ `union_sets` and $3m$ `find_set` operations. Both of them are $O(\alpha(n))$ on average, where $\alpha(n)$ is the inverse Ackerman function which can be considerd $O(1)$ in practice.

- Time complexity: $$O(n+m)$$

- Space complexity: $$O(n+m)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths-ii/solutions/6756766/)_

```python
class Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1:
    def minimumWeight(self, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        n = len(edges) + 1
        adj = [[] for _ in range(n)]
        for u, v, w in edges:
            adj[u].append((v, w))
            adj[v].append((u, w))

        # state for the size-based DSU
        parent = [*range(n)]
        size = [1] * n

        def find_set(v):
            while parent[v] != v:
                v, parent[v] = parent[v], parent[parent[v]]
            return v

        def union_sets(a, b):
            a, b = find_set(a), find_set(b)
            if size[a] < size[b]:
                a, b = b, a
            parent[b] = a
            size[a] += size[b]
            return a

        # index the queries by each of the vertices
        queries_by_v = [[] for _ in range(n)]
        for i, (a, b, c) in enumerate(queries):
            queries_by_v[a].append((b, c, i))
            queries_by_v[b].append((c, a, i))
            queries_by_v[c].append((a, b, i))

        visited = [False] * n

        # ancestor[head of a DSU set] will be the only node of that set
        # that is on the current path from the root
        ancestor = [*range(n)]

        # sum of edge weights from root
        dist = [0] * n

        answer = [0] * len(queries)

        def dfs(v: int):
            visited[v] = True

            # update all relevant answers
            for b, c, i in queries_by_v[v]:
                answer[i] += dist[v]
                if visited[b]:
                    answer[i] -= dist[ancestor[find_set(b)]]
                if visited[c]:
                    answer[i] -= dist[ancestor[find_set(c)]]

            # visit subtrees
            for u, w in adj[v]:
                if visited[u]:
                    continue

                dist[u] = dist[v] + w
                dfs(u)

                # union the subtree with the current set
                # and keep the ancestor value for the set
                # (because the head might be different now)
                ancestor[union_sets(v, u)] = v

        dfs(0)

        return answer
```

### 🐍 Python 2: [Python3] Path between A and B is unique — [`Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach2.py`](./Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach2.py)

#### 📝 Explanation

Important property: In a tree, a path between A and B is unique.

Consider CX, the shortest path from C to any node on the path AB.  Using the important property, the shortest paths AB, AC, BC must be AXB AXC BXC.  Therefore the required subgraph has weight AX + BX + CX, which is half of `dist(A,B) + dist(A,C) + dist(B,C)`.

Let's calculate this using code.  We use a BFS to populate `up[k][u], depth[u], dist0[u]`.  This is the `2^k`'th parent of `u`, the depth of `u`, and weighted distance from the root to `u`.  We can find LCA and therefore dist(a, b) with standard techniques.

_Explanation source: [original post](https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths-ii/solutions/6756302/)_

```python
class Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach2:
    def minimumWeight(self, edges, queries):
        n = len(edges) + 1
        LOG = n.bit_length()
        adj = [[] for _ in range(n)]
        for u, v, w in edges:
            adj[u].append([v, w])
            adj[v].append([u, w])

        up = [[-1] * n for _ in range(LOG)]
        depth = [0] * n
        dist0 = [0] * n

        queue = [0]
        for u in queue:
            for v, w in adj[u]:
                if v != up[0][u]:
                    up[0][v] = u
                    depth[v] = depth[u] + 1
                    dist0[v] = dist0[u] + w
                    queue.append(v)

        for k in range(LOG - 1):
            for v in range(n):
                p = up[k][v]
                up[k+1][v] = -1 if p < 0 else up[k][p]

        def lca(a, b):
            if depth[a] < depth[b]:
                a, b = b, a
            diff = depth[a] - depth[b]
            for k in range(LOG):
                if diff >> k & 1:
                    a = up[k][a]
            if a == b:
                return a
            for k in reversed(range(LOG)):
                if up[k][a] != up[k][b]:
                    a = up[k][a]
                    b = up[k][b]
            return up[0][a]

        def dist(a, b):
            c = lca(a, b)
            return dist0[a] + dist0[b] - 2 * dist0[c]

        ans = []
        for s1, s2, t in queries:
            d12 = dist(s1, s2)
            d1t = dist(s1, t)
            d2t = dist(s2, t)
            ans.append((d12 + d1t + d2t) // 2)
        return ans
```

### 🐍 Python 3: Euler tour, alternative to binary lifting — [`Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3.py`](./Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3.py)

#### 📝 Explanation

**Intuition**

We are still finding the LCA between any two nodes in order to calculate the distance, but with Euler tour instead of binary lifting. The answer for each query is `(dist(src1, src2) + dist(src1, dest) + dist(src2, dest)) // 2`.

**Approach**

If you take a Euler tour of the tree while recording the depths you travel through and the first time you visit a node, the shallowest node you pass through between the first times you visit node `u` and node `v` is the LCA that you can query with a segment tree. It's a bit more convenient than usual in this case since we only care about the depth of LCA, not its  identity.

**Complexity**

- Time complexity:
$$O(n + q \log n)$$

- Space complexity:
$$O(n + q)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths-ii/solutions/6755562/)_

```python
class SegmentTree:
    def __init__(self, data, default=0, func=max):
        """initialize the segment tree with data"""
        self._default = default
        self._func = func
        self._len = len(data)
        self._size = _size = 1 << (self._len - 1).bit_length()

        self.data = [default] * (2 * _size)
        self.data[_size:_size + self._len] = data
        for i in reversed(range(_size)):
            self.data[i] = func(self.data[i + i], self.data[i + i + 1])

    def __delitem__(self, idx):
        self[idx] = self._default

    def __getitem__(self, idx):
        return self.data[idx + self._size]

    def __setitem__(self, idx, value):
        idx += self._size
        self.data[idx] = value
        idx >>= 1
        while idx:
            self.data[idx] = self._func(self.data[2 * idx], self.data[2 * idx + 1])
            idx >>= 1

    def __len__(self):
        return self._len

    def query(self, start, stop):
        """func of data[start, stop)"""
        start += self._size
        stop += self._size

        res_left = res_right = self._default
        while start < stop:
            if start & 1:
                res_left = self._func(res_left, self.data[start])
                start += 1
            if stop & 1:
                stop -= 1
                res_right = self._func(self.data[stop], res_right)
            start >>= 1
            stop >>= 1

        return self._func(res_left, res_right)

    def __repr__(self):
        return "SegmentTree({0})".format(self.data)

class Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3:
    def minimumWeight(self, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        n = len(edges) + 1
        adj = [[] for _ in range(n)]
        for u, v, w in edges:
            adj[u].append((v, w))
            adj[v].append((u, w))
        euler = []
        index = [None] * n
        def dfs(prev, i, d):
            index[i] = len(euler)
            euler.append(d)
            for j, w in adj[i]:
                if j != prev:
                    dfs(i, j, d + w)
                    euler.append(d)
        dfs(None, 0, 0)
        st = SegmentTree(euler, default=inf, func=min)
        def dist(u, v):
            i, j = index[u], index[v]
            if i > j:
                i, j = j, i
            d = st.query(i, j + 1)
            d1, d2 = euler[i], euler[j]
            return d1 + d2 - 2*d
        ans = []
        for s1, s2, dest in queries:
            p1, p2 = dist(s1, dest), dist(s2, dest)
            bet = dist(s1, s2)
            ans.append((p1 + p2 + bet) // 2)
        return ans
```
