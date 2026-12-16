[← Back to Trees & Tries](../../README.md)

# 🧩 #2846 — Minimum Edge Weight Equilibrium Queries in a Tree (Python)

## 📖 Problem Statement

There is an undirected tree with `n` nodes labeled from `0` to `n - 1`. You are given the integer `n` and a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i, w_i]` indicates that there is an edge between nodes `u_i` and `v_i` with weight `w_i` in the tree.

You are also given a 2D integer array `queries` of length `m`, where `queries[i] = [a_i, b_i]`. For each query, find the **minimum number of operations** required to make the weight of every edge on the path from `a_i` to `b_i` equal. In one operation, you can choose any edge of the tree and change its weight to any value.

**Note** that:

  * Queries are **independent** of each other, meaning that the tree returns to its **initial state** on each new query.
  * The path from `a_i` to `b_i` is a sequence of **distinct** nodes starting with node `a_i` and ending with node `b_i` such that every two adjacent nodes in the sequence share an edge in the tree.



Return _an array_`answer` _of length_`m` _where_ `answer[i]` _is the answer to the_ `i^th` _query._

**Example 1:**

![](../java/images/lc_2846_minimum_edge_weight_equilibrium_queries_in_a_tree_img1.png)
    
    
    **Input:** n = 7, edges = [[0,1,1],[1,2,1],[2,3,1],[3,4,2],[4,5,2],[5,6,2]], queries = [[0,3],[3,6],[2,6],[0,6]]
    **Output:** [0,0,1,3]
    **Explanation:** In the first query, all the edges in the path from 0 to 3 have a weight of 1. Hence, the answer is 0.
    In the second query, all the edges in the path from 3 to 6 have a weight of 2. Hence, the answer is 0.
    In the third query, we change the weight of edge [2,3] to 2. After this operation, all the edges in the path from 2 to 6 have a weight of 2. Hence, the answer is 1.
    In the fourth query, we change the weights of edges [0,1], [1,2] and [2,3] to 2. After these operations, all the edges in the path from 0 to 6 have a weight of 2. Hence, the answer is 3.
    For each queries[i], it can be shown that answer[i] is the minimum number of operations needed to equalize all the edge weights in the path from a_i to b_i.
    

**Example 2:**

![](../java/images/lc_2846_minimum_edge_weight_equilibrium_queries_in_a_tree_img2.png)
    
    
    **Input:** n = 8, edges = [[1,2,6],[1,3,4],[2,4,6],[2,5,3],[3,6,6],[3,0,8],[7,0,2]], queries = [[4,6],[0,4],[6,5],[7,4]]
    **Output:** [1,2,2,3]
    **Explanation:** In the first query, we change the weight of edge [1,3] to 6. After this operation, all the edges in the path from 4 to 6 have a weight of 6. Hence, the answer is 1.
    In the second query, we change the weight of edges [0,3] and [3,1] to 6. After these operations, all the edges in the path from 0 to 4 have a weight of 6. Hence, the answer is 2.
    In the third query, we change the weight of edges [1,3] and [5,2] to 6. After these operations, all the edges in the path from 6 to 5 have a weight of 6. Hence, the answer is 2.
    In the fourth query, we change the weights of edges [0,7], [0,3] and [1,3] to 6. After these operations, all the edges in the path from 7 to 4 have a weight of 6. Hence, the answer is 3.
    For each queries[i], it can be shown that answer[i] is the minimum number of operations needed to equalize all the edge weights in the path from a_i to b_i.
    

**Constraints:**

  * `1 <= n <= 10^4`
  * `edges.length == n - 1`
  * `edges[i].length == 3`
  * `0 <= u_i, v_i < n`
  * `1 <= w_i <= 26`
  * The input is generated such that `edges` represents a valid tree.
  * `1 <= queries.length == m <= 2 * 10^4`
  * `queries[i].length == 2`
  * `0 <= a_i, b_i < n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1_test.py`](../../../../../../test/python/trees/lc_2846_minimum_edge_weight_equilibrium_queries_in_a_tree/Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1_test.py) · [`Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach2_test.py`](../../../../../../test/python/trees/lc_2846_minimum_edge_weight_equilibrium_queries_in_a_tree/Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach2_test.py)

### 🐍 Python 1: Bitmask + graph solution [EXPLAINED] — [`Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1.py`](./Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1.py)

#### 📝 Explanation

**Intuition**

Find the least number of operations to make all paths between queried nodes use the same weight. To do this, we need to calculate the most frequent weight in each path and subtract it from the total edges between the nodes.

**Approach**

I use a graph, queries, and Tarjan's algorithm with disjoint sets to compute the Lowest Common Ancestor (LCA), then count edge weights along paths using prefix sums and calculate results by comparing frequencies from the root to queried nodes.

**Complexity**

- Time complexity:
O(n + q + n * w) where n is the number of nodes, q is the number of queries, and w (up to 26) is the range of edge weights; most operations involve visiting each node and edge once or counting weights efficiently.

- Space complexity:
O(n * w) for storing weight counts for each node and O(n + q) for the graph and query storage, using arrays, dictionaries, and prefix sums efficiently to minimize overhead.

_Explanation source: [original post](https://leetcode.com/problems/minimum-edge-weight-equilibrium-queries-in-a-tree/solutions/6286098/)_

```python
class Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1:
    def minOperationsQueries(self, n, edges, queries):
        # Step 1: Build the adjacency list representation of the graph
        graph = defaultdict(list)
        for u, v, w in edges:
            graph[u].append((v, w))  # Add edge from u to v with weight w
            graph[v].append((u, w))  # Add edge from v to u with weight w (undirected graph)

        # Step 2: Prepare queries to find the Lowest Common Ancestor (LCA)
        m = len(queries)  # Number of queries
        query = defaultdict(list)  # Stores query pairs for each node
        for i, (u, v) in enumerate(queries):
            query[u].append((v, i))  # Add query for node u
            if u != v:
                query[v].append((u, i))  # Add reverse query for node v if u != v

        # Step 3: Initialize Disjoint Set Union (DSU) for Tarjan's algorithm
        parent = list(range(n))  # Parent array for DSU

        def find(x):
            # Path compression to efficiently find the root of a set
            if x != parent[x]:
                parent[x] = find(parent[x])
            return parent[x]

        # Step 4: Prepare arrays for weight counts and LCA results
        cnt = [[0] * 27 for _ in range(n)]  # Frequency of weights from root to each node
        path = [0] * 27  # Temporary array for path weight frequencies
        lca = [0] * m  # Stores the LCA for each query
        color = [0] * n  # Visitation state: 0 - not visited, 1 - visiting, 2 - visited

        # Step 5: Define Tarjan's LCA algorithm
        def tarjan(cur, pre):
            # Store the weight frequency up to the current node
            cnt[cur] = path[:]
            color[cur] = 1  # Mark node as visiting

            # Traverse all adjacent nodes
            for child, w in graph[cur]:
                if color[child] != 0:  # Skip visited nodes
                    continue
                path[w] += 1  # Increment the weight count
                tarjan(child, cur)  # Recur for the child node
                path[w] -= 1  # Decrement the weight count after recursion
                parent[child] = cur  # Union: Set the parent of the child as the current node

            # Process queries for the current node
            for node, idx in query[cur]:
                # If the other node in the query is either the current node or already visited
                if node == cur or color[node] == 2:
                    lca[idx] = find(node)  # Find the LCA of the two nodes

            color[cur] = 2  # Mark node as fully visited

        # Start Tarjan's LCA algorithm from the root node (assumed to be 0)
        tarjan(0, -1)

        # Step 6: Compute the result for each query
        result = []
        for i, (u, v) in enumerate(queries):
            total_edges, max_frequency = 0, 0
            # Calculate the total and maximum frequency for each weight
            for j in range(1, 27):
                # Number of edges of weight j in the path between u and v
                current_count = cnt[u][j] + cnt[v][j] - 2 * cnt[lca[i]][j]
                total_edges += current_count  # Add to total edge count
                max_frequency = max(max_frequency, current_count)  # Track the maximum frequency
            # The result is the total edges minus the most frequent weight count
            result.append(total_edges - max_frequency)

        return result
```

### 🐍 Python 2: Binary Lifting + LCA + Prefix || With prerequisite problem + Hint — [`Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach2.py`](./Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach2.py)

#### 📝 Explanation

**Prerequisites**

1. Binary lifting
2. LCA using Binary Lifting
3. solve this first :
        https://cses.fi/problemset/task/1135
        its solutions for reference :
            https://cses.fi/paste/f18ebcbb55426d0e10ba2a6/
**Now this problem is easy**

**Intuition / Hint**

can we somehow know what is the most frequent element on path `u->v`?
Look at constraints : $w<=26$ => can we use prefix sum from root to each node for frequencies

**Approach**

To minimize the number of operations required to make all edge weights on a path equal, we should identify the **most frequent edge weight** currently on that path. We then change all the remaining edges to match this most frequent weight. Because the maximum edge weight is small $(w <= 26)$, we can easily **track the frequencies** of all possible weights from the root to every node using a prefix sum array.
1. **Tree Preprocessing (DFS):** Root the tree arbitrarily at node 0. Traverse the tree using DFS to compute the `depth` of each node. Simultaneously, build a prefix frequency array `f[u][w]` that stores the count of edges with weight `w` on the path from the root to node `u`.
2. **Binary Lifting:** Precompute an `up` table where `up[i][j]` stores the $2^jth$ ancestor of node `i`. This allows us to find the Lowest Common Ancestor (LCA) of any two nodes in $O(\log N)$ time.
3. **Answering Queries:** For any query `(u, v)`:
   * Find their Lowest Common Ancestor: `l = lca(u, v)`.
   * The total length of the path (total edges) is given by: `dist = depth[u] + depth[v] - 2 * depth[l]`.
   * The frequency of any specific weight `w` on the path between `u` and `v` can be found using our prefix sums: `freq(w) = f[u][w] + f[v][w] - 2 * f[l][w]`.
   * Iterate through all possible weights (1 to 26) to find the maximum frequency (`maxi`).
   * The minimum operations required for the query is simply the total path distance minus the frequency of the most common element: `dist - maxi`.

**Complexity**

- **Time complexity:**
  - **Preprocessing:** $O(N \log N + N \times 26)$ to build the binary lifting table and the prefix sum frequencies.
  - **Queries:** $O(M \times (\log N + 26))$ where $M$ is the number of queries. For each query, finding the LCA takes $O(\log N)$ and checking all weights takes $O(26)$.
  - **Total Time Complexity:** $O((N + M) \log N)$

- **Space complexity:**
  - **Binary Lifting Table (`up`):** $O(N \log N)$
  - **Frequency Array (`f`):** $O(N \times 26)$
  - **Total Space Complexity:** $O(N \log N)$

_Explanation source: [original post](https://leetcode.com/problems/minimum-edge-weight-equilibrium-queries-in-a-tree/solutions/8332431/)_

```python
class Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach2:
    def minOperationsQueries(self, n: int, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        maxbits = n.bit_length() + 1
        adj = [[] for _ in range(n)]

        for u, v, w in edges:
            adj[u].append((v, w))
            adj[v].append((u, w))

        up = [[0] * maxbits for _ in range(n)]
        depth = [0] * n
        f = [[0] * 27 for _ in range(n)]

        def dfs(u: int, p: int):
            up[u][0] = p
            for nb, w in adj[u]:
                if nb == p:
                    continue
                depth[nb] = depth[u] + 1

                # Copy frequencies from parent and add the new edge weight
                for i in range(27):
                    f[nb][i] = f[u][i]
                f[nb][w] += 1

                dfs(nb, u)

        dfs(0, 0)

        # Build binary lifting table
        for j in range(1, maxbits):
            for i in range(n):
                up[i][j] = up[up[i][j-1]][j-1]

        def get_kth_ancestor(node: int, k: int) -> int:
            for j in range(maxbits):
                if (k >> j) & 1:
                    node = up[node][j]
            return node

        def get_lca(u: int, v: int) -> int:
            if depth[u] > depth[v]:
                u = get_kth_ancestor(u, depth[u] - depth[v])
            elif depth[v] > depth[u]:
                v = get_kth_ancestor(v, depth[v] - depth[u])

            if u == v:
                return u

            for j in range(maxbits - 1, -1, -1):
                if up[u][j] != up[v][j]:
                    u = up[u][j]
                    v = up[v][j]

            return up[u][0]

        ans = []
        for u, v in queries:
            lca_node = get_lca(u, v)
            dist = depth[u] + depth[v] - 2 * depth[lca_node]

            max_freq = 0
            for w in range(27):
                freq = f[u][w] + f[v][w] - 2 * f[lca_node][w]
                if freq > max_freq:
                    max_freq = freq

            ans.append(dist - max_freq)

        return ans
```
