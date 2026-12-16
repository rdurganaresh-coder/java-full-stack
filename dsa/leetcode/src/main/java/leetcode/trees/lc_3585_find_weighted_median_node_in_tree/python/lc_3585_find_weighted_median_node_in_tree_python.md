[← Back to Trees & Tries](../../README.md)

# 🧩 #3585 — Find Weighted Median Node in Tree (Python)

## 📖 Problem Statement

You are given an integer `n` and an **undirected, weighted** tree rooted at node 0 with `n` nodes numbered from 0 to `n - 1`. This is represented by a 2D array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i, w_i]` indicates an edge from node `u_i` to `v_i` with weight `w_i`.

The **weighted median node** is defined as the **first** node `x` on the path from `u_i` to `v_i` such that the sum of edge weights from `u_i` to `x` is **greater than or equal to half** of the total path weight.

You are given a 2D integer array `queries`. For each `queries[j] = [u_j, v_j]`, determine the weighted median node along the path from `u_j` to `v_j`.

Return an array `ans`, where `ans[j]` is the node index of the weighted median for `queries[j]`.

**Example 1:**

**Input:** n = 2, edges = [[0,1,7]], queries = [[1,0],[0,1]]

**Output:** [0,1]

**Explanation:**

![](../java/images/lc_3585_find_weighted_median_node_in_tree_img1.png)

Query | Path | Edge  
Weights | Total  
Path  
Weight | Half | Explanation | Answer  
---|---|---|---|---|---|---  
`[1, 0]` | `1 → 0` | `[7]` | 7 | 3.5 | Sum from `1 → 0 = 7 >= 3.5`, median is node 0. | 0  
`[0, 1]` | `0 → 1` | `[7]` | 7 | 3.5 | Sum from `0 → 1 = 7 >= 3.5`, median is node 1. | 1  
  
**Example 2:**

**Input:** n = 3, edges = [[0,1,2],[2,0,4]], queries = [[0,1],[2,0],[1,2]]

**Output:** [1,0,2]

**E****xplanation:**

![](../java/images/lc_3585_find_weighted_median_node_in_tree_img2.png)

Query | Path | Edge  
Weights | Total  
Path  
Weight | Half | Explanation | Answer  
---|---|---|---|---|---|---  
`[0, 1]` | `0 → 1` | `[2]` | 2 | 1 | Sum from `0 → 1 = 2 >= 1`, median is node 1. | 1  
`[2, 0]` | `2 → 0` | `[4]` | 4 | 2 | Sum from `2 → 0 = 4 >= 2`, median is node 0. | 0  
`[1, 2]` | `1 → 0 → 2` | `[2, 4]` | 6 | 3 | Sum from `1 → 0 = 2 < 3`.  
Sum from `1 → 2 = 2 + 4 = 6 >= 3`, median is node 2. | 2  
  
**Example 3:**

**Input:** n = 5, edges = [[0,1,2],[0,2,5],[1,3,1],[2,4,3]], queries = [[3,4],[1,2]]

**Output:** [2,2]

**Explanation:**

![](../java/images/lc_3585_find_weighted_median_node_in_tree_img3.png)

Query | Path | Edge  
Weights | Total  
Path  
Weight | Half | Explanation | Answer  
---|---|---|---|---|---|---  
`[3, 4]` | `3 → 1 → 0 → 2 → 4` | `[1, 2, 5, 3]` | 11 | 5.5 | Sum from `3 → 1 = 1 < 5.5`.  
Sum from `3 → 0 = 1 + 2 = 3 < 5.5`.  
Sum from `3 → 2 = 1 + 2 + 5 = 8 >= 5.5`, median is node 2. | 2  
`[1, 2]` | `1 → 0 → 2` | `[2, 5]` | 7 | 3.5 |  Sum from `1 → 0 = 2 < 3.5`.  
Sum from `1 → 2 = 2 + 5 = 7 >= 3.5`, median is node 2. | 2  
  
**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i] == [u_i, v_i, w_i]`
  * `0 <= u_i, v_i < n`
  * `1 <= w_i <= 10^9`
  * `1 <= queries.length <= 10^5`
  * `queries[j] == [u_j, v_j]`
  * `0 <= u_j, v_j < n`
  * The input is generated such that `edges` represents a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3585_FindWeightedMedianNodeInTree_Approach1_test.py`](../../../../../../test/python/trees/lc_3585_find_weighted_median_node_in_tree/Solution3585_FindWeightedMedianNodeInTree_Approach1_test.py) · [`Solution3585_FindWeightedMedianNodeInTree_Approach2_test.py`](../../../../../../test/python/trees/lc_3585_find_weighted_median_node_in_tree/Solution3585_FindWeightedMedianNodeInTree_Approach2_test.py) · [`Solution3585_FindWeightedMedianNodeInTree_Approach3_test.py`](../../../../../../test/python/trees/lc_3585_find_weighted_median_node_in_tree/Solution3585_FindWeightedMedianNodeInTree_Approach3_test.py)

### 🐍 Python 1: LCA + Binary Lifting in Python — [`Solution3585_FindWeightedMedianNodeInTree_Approach1.py`](./Solution3585_FindWeightedMedianNodeInTree_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This problem is a good variant of the classical lowest common ancestor (LCA) problem.

**Approach**

<!-- Describe your approach to solving the problem. -->
The median distance between $u$ and $v$ can be defined as $M = \frac{D_{u, v}}{2}$, where $D_{u, v}$ is the distance between $u$ and $v$ that can be obtained by using LCA with precomputated distance from the root to each node.

There are four cases to consider:

- If $u$ is an ancestor of $v$, then we find the first node $x$ on the path from $0$ to $v$ with $D_{0, x} \ge D_{0, u} + M$.
- If $v$ is an ancestor of $u$, then we find the last node $x$ on the path from $0$ to $u$ with $D_{0, x} \le D_{0, v} + M$.
- If $a$ is the LCA of $u$ and $v$ and $D_{a, u} \ge M$, then we find the last node $x$ on the path from $0$ to $u$ with $D_{0, x} \le D_{0, a} + D_{a, u} - M$.
- If $a$ is the LCA of $u$ and $v$ and $D_{a, u} < M$, then we find the first node $x$ on the path from $0$ to $v$ with $D_{0, x} \ge D_{0, a} + M - D_{a, u}$.

In this way, we transform the problem into another one, where the goal is to find the first or the last node with a distance from the root. A slight revision to the classic binary lifting algorithm can solve it in $O(\log N)$ for each query.

**Complexity**

- Time complexity: $O(N \log N)$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(N \log N)$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-weighted-median-node-in-tree/solutions/6844785/)_

```python
class LCA:
    def __init__(self, graph, root=0):
        self.graph = graph
        self.ancestors = defaultdict(list)
        self.time_in = dict()
        self.time_out = dict()
        self.timer = 0
        self.depth = dict()
        self.dist = dict()
        self.dfs(root, root, [root])

    def dfs(self, v, parent, path, d=0):
        self.timer += 1
        self.time_in[v] = self.timer
        up = 1
        while len(path) >= up:
            self.ancestors[v].append(path[-up])
            up *= 2
        self.depth[v] = len(path)
        self.dist[v] = d
        path.append(v)
        for u, w in self.graph[v].items():
            if u != parent:
                self.dfs(u, v, path, d + w)
        path.pop()
        self.timer += 1
        self.time_out[v] = self.timer

    def is_ancestor(self, u, v):
        return self.time_in[u] <= self.time_in[v] \
               and self.time_out[u] >= self.time_out[v]

    def lca(self, u, v):
        if self.is_ancestor(u, v):
            return u
        elif self.is_ancestor(v, u):
            return v
        d = len(self.ancestors[u]) - 1
        while d >= 0:
            d = min(d, len(self.ancestors[u]) - 1)
            if not self.is_ancestor(self.ancestors[u][d], v):
                u = self.ancestors[u][d]
            d -= 1
        return self.ancestors[u][0]

    def distance(self, u, v):
        a = self.lca(u, v)
        if a in {u, v}:
            return abs(self.dist[v] - self.dist[u])
        return (self.dist[u] - self.dist[a]) + (self.dist[v] - self.dist[a])

    def find_node_dist(self, u, distance, mode=0):
        """mode 0: find the first node between root and u with a distance >= distance
           mode 1: find the last node between root and u with a distance <= distance
        """
        d = len(self.ancestors[u]) - 1
        m = u
        while d >= 0:
            d = min(d, len(self.ancestors[u]) - 1)
            v = self.ancestors[u][d]
            if self.dist[v] >= distance:
                m = v
                u = self.ancestors[u][d]
            d -= 1
        if mode == 0 or self.dist[m] == distance:
            return m
        return self.ancestors[m][0]

    def median(self, u, v):
        goal = (self.distance(u, v)) / 2
        a = self.lca(u, v)
        if u == a:
            return self.find_node_dist(v, goal + self.dist[u])
        elif v == a:
            return self.find_node_dist(u, goal + self.dist[v], 1)
        else:
            d = self.distance(a, u)
            if d >= goal:
                return self.find_node_dist(u, d - goal + self.dist[a], 1)
            else:
                return self.find_node_dist(v, goal - d + self.dist[a])

class Solution3585_FindWeightedMedianNodeInTree_Approach1:
    def findMedian(self, n: int, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        graph = defaultdict(dict)
        for u, v, w in edges:
            graph[u][v] = graph[v][u] = w
        lca = LCA(graph)
        return [lca.median(u, v) for u, v in queries]
```

### 🐍 Python 2: 100% Beats | (C, C++, Python, Java, JS, Go, Swift, PHP) | Easy Sorting — [`Solution3585_FindWeightedMedianNodeInTree_Approach2.py`](./Solution3585_FindWeightedMedianNodeInTree_Approach2.py)

#### 📝 Explanation

**Intuition**

We want to find the weighted median node along the unique tree path between two nodes `u` and `v`. Any path in a tree splits cleanly at `lca = LCA(u, v)` into two directed segments: `u -> lca` and `lca -> v`. Using a single rooted DFS from node `0`, we can precompute `depth[x]` and `costs[x]` (path weight from root `0` to `x`), allowing us to compute the total path weight in $O(1)$ as `costs[u] + costs[v] - 2 * costs[lca]` and jump to any ancestor in $O(\log n)$ using binary lifting.

**Approach**

1. Build an undirected weighted adjacency list of size `n` and root the tree at node `0`.
2. Compute `depth[node]`, `costs[node]`, and immediate parent `parent[node][0]`, then fill the binary lifting table `parent[node][j]` for powers of two up to `LOG = 18` ($2^{17} > 10^5$).
3. For each query `(u, v)`:
   - Find `lca = findLCA(u, v)` and `totalCost = costs[u] + costs[v] - 2 * costs[lca]`.
   - If `costs[u] == costs[v]`, return `lca`.
   - Otherwise, binary search over ancestor steps `mid` from `0` to `depth[endpoint] - depth[lca]` (using `getKthAncestor`) and compare `2 * dist` against `totalCost` using 64-bit integers to avoid floating-point rounding and overflow.

**Complexity**

- Time complexity: <!-- Add your time complexity here, e.g. $$O(n \log n + q \log^2 n)$$ -->

- Space complexity: <!-- Add your space complexity here, e.g. $$O(n \log n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-weighted-median-node-in-tree/solutions/8618076/)_

```python
class Solution3585_FindWeightedMedianNodeInTree_Approach2:
    def findMedian(self, n: int, edges: list[list[int]], queries: list[list[int]]) -> list[int]:
        LOG = 18
        tree = [[] for _ in range(n)]
        for u, v, w in edges:
            tree[u].append((v, w))
            tree[v].append((u, w))

        parent = [[-1] * LOG for _ in range(n)]
        costs = [0] * n
        depth = [0] * n

        stack = [(0, -1, 0, 0)]
        while stack:
            node, par, cur_cost, dep = stack.pop()
            parent[node][0] = par
            costs[node] = cur_cost
            depth[node] = dep
            for adj, w in tree[node]:
                if adj != par:
                    stack.append((adj, node, cur_cost + w, dep + 1))

        for j in range(1, LOG):
            for i in range(n):
                cur_par = parent[i][j - 1]
                if cur_par != -1:
                    parent[i][j] = parent[cur_par][j - 1]

        def find_lca(u: int, v: int) -> int:
            if depth[u] < depth[v]:
                u, v = v, u
            diff = depth[u] - depth[v]
            for k in range(LOG):
                if diff & (1 << k):
                    u = parent[u][k]
            if u == v:
                return u
            for k in range(LOG - 1, -1, -1):
                if parent[u][k] != parent[v][k]:
                    u = parent[u][k]
                    v = parent[v][k]
            return parent[u][0]

        def get_kth_ancestor(node: int, k: int) -> int:
            for j in range(LOG):
                if k & (1 << j):
                    node = parent[node][j]
                    if node == -1:
                        break
            return node

        def find_between(u: int, lca: int, total_cost: int, less: bool) -> int:
            low, high = 0, depth[u] - depth[lca]
            ans = u
            while low <= high:
                mid = (low + high) // 2
                x = get_kth_ancestor(u, mid)
                dist = costs[u] - costs[x]
                if not less:
                    if 2 * dist >= total_cost:
                        ans = x
                        high = mid - 1
                    else:
                        low = mid + 1
                else:
                    if 2 * dist <= total_cost:
                        ans = x
                        low = mid + 1
                    else:
                        high = mid - 1
            return ans

        ans = []
        for u, v in queries:
            lca = find_lca(u, v)
            total_cost = costs[u] + costs[v] - 2 * costs[lca]
            if costs[u] == costs[v]:
                ans.append(lca)
            elif costs[u] > costs[v]:
                ans.append(find_between(u, lca, total_cost, False))
            else:
                ans.append(find_between(v, lca, total_cost, True))
        return ans
```

### 🐍 Python 3: Python3 | Binary Lifting | Binary Search | Simple | O(n log n) — [`Solution3585_FindWeightedMedianNodeInTree_Approach3.py`](./Solution3585_FindWeightedMedianNodeInTree_Approach3.py)

#### 📝 Explanation

**Approach**

1. We can use binary lifting to find the lowest common ancestor (LCA) of the two nodes u, v in the query.
2. Using Dfs we can find the costs from root node 0 to every node x
3. Total Path Cost = costs[u] + costs[v] - 2* costs[lca]. We can get half Path Cost
4. If costs[u] > costs[v], straightforward binary search between the depths of u and lca to find a node whose cost is greater than or equal to halfCost and move down away from LCA
5. But if costs[u] < costs[v], then find a node from v whose cost is less than or equal to halfCost and move up towards LCA

**Complexity**

- Time complexity:
O(n logn) - Building the binary lifting table and binary search for each query

- Space complexity:
O(n logn)

_Explanation source: [original post](https://leetcode.com/problems/find-weighted-median-node-in-tree/solutions/6844956/)_

```python
class Solution3585_FindWeightedMedianNodeInTree_Approach3:
    def findMedian(self, n: int, edges: List[List[int]], queries: List[List[int]]) -> List[int]:

        tree = defaultdict(list)
        for u, v, cost in edges:
            tree[u].append((v, cost))
            tree[v].append((u, cost))

        parent = [[-1]*32 for _ in range(n)]
        costs = [0]*n
        depth = [0]*n

        def dfs(node, par, curCost, dep):
            parent[node][0] = par
            costs[node] = curCost
            depth[node] = dep

            for adj, cost in tree[node]:
                if adj != par:
                    dfs(adj, node, curCost + cost, dep+1)

        def buildTree(tree):

            dfs(0, -1, 0, 0)
            for i in range(n):
                for j in range(1, 32):
                    curPar = parent[i][j-1]
                    parent[i][j] = parent[curPar][j-1] if curPar != -1 else -1

        buildTree(tree)

        def findLCA(u, v):
            if depth[u] < depth[v]:
                u, v = v, u
            diff = depth[u] - depth[v]
            for kx in range(32):
                if diff & (1 << kx):
                    u = parent[u][kx]

            if u == v:
                return u

            for k in range(31, -1, -1):
                if parent[u][k] != parent[v][k]:
                    u = parent[u][k]
                    v = parent[v][k]

            return parent[u][0]

        def get_kth_ancestor(node, k):
            for j in range(32):
                if k & (1 << j):
                    node = parent[node][j]
                    if node == -1:
                        break
            return node

        def findBetween(u, lca, halfCost, less):

            low, high = 0, depth[u]-depth[lca]

            ans = u
            # print(ans, low, high)

            while low <= high:
                mid = (low + high)//2
                x = get_kth_ancestor(u, mid)

                if less == 0:
                    if costs[u] - costs[x] >= halfCost:
                        ans = x
                        high = mid - 1
                    else:
                        low = mid + 1
                else:
                    if costs[u] - costs[x] <= halfCost:
                        ans = x
                        low = mid + 1
                    else:
                        high = mid - 1

            return ans




        def findMedian(u, v):
            lca = findLCA(u, v)
            totalCost = costs[u] + costs[v] - 2*costs[lca]

            if costs[u] == costs[v]:
                return lca

            if costs[u] > costs[v]:
                return findBetween(u, lca, totalCost / 2, 0)

            return findBetween(v, lca, totalCost / 2, 1)

        ans = []
        for u, v in queries:
            ans.append(findMedian(u, v))
        return ans
```
