[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #3419 — Minimize the Maximum Edge Weight of Graph (Python)

## 📖 Problem Statement

You are given two integers, `n` and `threshold`, as well as a **directed** weighted graph of `n` nodes numbered from 0 to `n - 1`. The graph is represented by a **2D** integer array `edges`, where `edges[i] = [A_i, B_i, W_i]` indicates that there is an edge going from node `A_i` to node `B_i` with weight `W_i`.

You have to remove some edges from this graph (possibly **none**), so that it satisfies the following conditions:

  * Node 0 must be reachable from all other nodes.
  * The **maximum** edge weight in the resulting graph is **minimized**.
  * Each node has **at most** `threshold` outgoing edges.



Return the **minimum** possible value of the **maximum** edge weight after removing the necessary edges. If it is impossible for all conditions to be satisfied, return -1.

**Example 1:**

**Input:** n = 5, edges = [[1,0,1],[2,0,2],[3,0,1],[4,3,1],[2,1,1]], threshold = 2

**Output:** 1

**Explanation:**

![](../java/images/lc_3419_minimize_the_maximum_edge_weight_of_graph_img1.png)

Remove the edge `2 -> 0`. The maximum weight among the remaining edges is 1.

**Example 2:**

**Input:** n = 5, edges = [[0,1,1],[0,2,2],[0,3,1],[0,4,1],[1,2,1],[1,4,1]], threshold = 1

**Output:** -1

**Explanation:**

It is impossible to reach node 0 from node 2.

**Example 3:**

**Input:** n = 5, edges = [[1,2,1],[1,3,3],[1,4,5],[2,3,2],[3,4,2],[4,0,1]], threshold = 1

**Output:** 2

**Explanation:**

![](../java/images/lc_3419_minimize_the_maximum_edge_weight_of_graph_img2.png)

Remove the edges `1 -> 3` and `1 -> 4`. The maximum weight among the remaining edges is 2.

**Example 4:**

**Input:** n = 5, edges = [[1,2,1],[1,3,3],[1,4,5],[2,3,2],[4,0,1]], threshold = 1

**Output:** -1

**Constraints:**

  * `2 <= n <= 10^5`
  * `1 <= threshold <= n - 1`
  * `1 <= edges.length <= min(10^5, n * (n - 1) / 2).`
  * `edges[i].length == 3`
  * `0 <= A_i, B_i < n`
  * `A_i != B_i`
  * `1 <= W_i <= 10^6`
  * There **may be** multiple edges between a pair of nodes, but they must have unique weights.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1_test.py`](../../../../../../test/python/graphs/lc_3419_minimize_the_maximum_edge_weight_of_graph/Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1_test.py) · [`Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach2_test.py`](../../../../../../test/python/graphs/lc_3419_minimize_the_maximum_edge_weight_of_graph/Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach2_test.py) · [`Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3_test.py`](../../../../../../test/python/graphs/lc_3419_minimize_the_maximum_edge_weight_of_graph/Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3_test.py)

### 🐍 Python 1: Python3 || weighted bin search || T/S: 56% / 22% — [`Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1.py`](./Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1.py)

#### 📝 Explanation

[https://leetcode.com/problems/minimize-the-maximum-edge-weight-of-graph/submissions/1506554505/](https://leetcode.com/problems/minimize-the-maximum-edge-weight-of-graph/submissions/1506554505/)

I could be wrong, but I think that time complexity is *O*(*N* ^2 * log(*W*)) and space complexity is *O*(*N*^2), in which *N* ~ `n` and *W* ~ `wgt_lim`.

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-maximum-edge-weight-of-graph/solutions/6270779/)_

```python
class Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1:
    def minMaxWeight(self, n: int, edges: List[List[int]], threshold: int) -> int:

        def dp(mx_wgt: int, end: int, seen: List)-> int:

            seen[end] = res = 1

            for beg, wgt  in graph[end]:
                if seen[beg]: continue
                if wgt <= mx_wgt:
                    res+= dp(mx_wgt, beg, seen)

            return res


        graph = [[] for _ in range(n)]
        for beg, end, wgt in edges:
            graph[end].append((beg, wgt))

        _, _, wgts = zip(*edges)
        wgt_lim = max(wgts) + 1
        left, rght = 1, wgt_lim

        while left < rght:

            mid = (left + 2 * rght) // 3
            if dp(mid, 0, [0] * n) == n: rght = mid
            else: left = mid + 1

        return left if left < wgt_lim else -1
```

### 🐍 Python 2: ONE LINE python3 solution [TRIVIAL] — [`Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach2.py`](./Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach2.py)

```python
class Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach2:
    def minMaxWeight(self, n: int, edges: List[List[int]], threshold: int) -> int:
        return (lambda tup: (lambda res, visited: max(res) if len(visited) == n else -1)(tup[0], tup[1]))((lambda tup: (lambda used, visited, res, q, graph: ([res, visited] + [(None, (lambda weight, a, b, blank:[[visited.update({a, b}), res.update({weight}), used.update({b:used[b] + 1})] + [heapq.heappush(q, (w2, b, n2)) for w2, n2 in graph[b] if (n2 not in visited and used[n2] < threshold)] if b not in visited else None])((lambda x:x[0])(q[0]), (lambda x:x[1])(q[0]), (lambda x:x[2])(q[0]), heapq.heappop(q)))[0] if q else None for i in range(100000)])[0:2])(defaultdict(int), set(), set(), tup[0], tup[1]))((lambda qu, graph: ([qu, graph] + [heapq.heappush(qu, (weight, 0, other_node)) for weight, other_node in graph[0]])[0:2])([], (lambda g: ([g] + [g[b].append((weight, a)) for a, b, weight in edges])[0])(defaultdict(list)))))
```

### 🐍 Python 3: Finding Shortest Paths in the Reversed Graph — [`Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3.py`](./Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3.py)

#### 📝 Explanation

**Approach**

- Reverse the edges and build the adjacency list.
- Use BFS starting from node 0, picking the shortest edge at each step.
- If all nodes are visited, return the maximum edge weight encountered; otherwise, return -1.

**Complexity**

- Time complexity:
$$O(E*logN)$$

- Space complexity:
$$O(E+N)$$

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-maximum-edge-weight-of-graph/solutions/6267672/)_

```python
class Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3:
    def minMaxWeight(self, n: int, edges: List[List[int]], threshold: int) -> int:
        adj = defaultdict(list)
        for [a, b, w] in edges:
            adj[b].append((a, w))

        res = 0
        seen = set()
        pq = [(0, 0)]

        while pq:
            w, node = heappop(pq)
            if node in seen:
                continue
            seen.add(node)
            res = max(res, w)
            for nei, wei in adj[node]:
                heappush(pq, (wei, nei))

        return res if len(seen) == n else -1
```
